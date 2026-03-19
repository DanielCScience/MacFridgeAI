package Project.MacFridgeAI.controller;

import Project.MacFridgeAI.model.FoodItemModel;
import Project.MacFridgeAI.service.FoodItemService;
import Project.MacFridgeAI.service.GeminiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
public class RecipeController {

    private GeminiService geminiService;
    private FoodItemService service;

    public RecipeController(GeminiService geminiService, FoodItemService service) {
        this.geminiService = geminiService;
        this.service = service;
    }

    @GetMapping("/generateRaw")
    public Mono<ResponseEntity<String>> generateRecipe(){
        List<FoodItemModel> foodItems = service.listar();
        return  geminiService.generateRecipe(foodItems)
                .map(recipe -> ResponseEntity.ok(recipe))
                .defaultIfEmpty(ResponseEntity.noContent().build());

    }
}
