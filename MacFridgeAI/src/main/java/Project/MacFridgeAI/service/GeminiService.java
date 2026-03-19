package Project.MacFridgeAI.service;

import Project.MacFridgeAI.model.FoodItemModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class GeminiService {

    private final WebClient webClient;
    private String apiKey = System.getenv("GEMINI_API_KEY");

    public GeminiService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> generateRecipe(List<FoodItemModel> fooditems) {

        String alimentos = fooditems.stream()
                .map(item->String.format("%s (%s) - Quantidade: %d, Validade: %s", item.getNome(),item.getCategoria(), item.getQuantidade(), item.getValidade()))
                .collect(Collectors.joining("\n"));

        String prompt = "Baseada no meu banco de dados faça uma receita com os seguintes itens:\n " + alimentos;

        Map<String, Object> requestBody = Map.of(
                "system_instruction", Map.of(
                        "parts", List.of(
                                Map.of("text", "Você é um assistente que cria receitas.")
                        )
                ),
                "contents", List.of(
                        Map.of(
                                "role", "user",
                                "parts", List.of(
                                        Map.of("text", prompt)
                                )
                        )
                )
        );

        // envia o prompt
        return webClient.post()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .header("x-goog-api-key", apiKey) // Certifique-se de que sua variável apiKey está acessível aqui
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(), response ->
                        response.bodyToMono(String.class)
                                .doOnNext(body -> System.out.println("ERRO GEMINI: " + body))
                                .flatMap(body -> Mono.error(new RuntimeException("Erro Gemini: " + body)))
                ) // intercepta erros 4xx(ClientError) e loga o body da resposta
                .bodyToMono(Map.class)
                .map(response -> {
                    // Navegando no JSON de resposta com segurança
                    var candidates = (List<Map<String, Object>>) response.get("candidates");

                    if (candidates != null && !candidates.isEmpty()) {
                        var content = (Map<String, Object>) candidates.get(0).get("content");
                        var parts = (List<Map<String, Object>>) content.get("parts");

                        if (parts != null && !parts.isEmpty()) {
                            return parts.get(0).get("text").toString();
                        }
                    }
                    return "Nenhuma receita foi gerada";
                });
    }
}
