# 🧊 MacFridge AI - API de Gestão Inteligente de Alimentos

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3-green?style=for-the-badge&logo=spring)
![WebFlux](https://img.shields.io/badge/Spring_WebFlux-Reactive-blue?style=for-the-badge&logo=spring)
![Gemini AI](https://img.shields.io/badge/Google_Gemini-API-purple?style=for-the-badge&logo=google)
![H2 Database](https://img.shields.io/badge/Database-H2-lightgrey?style=for-the-badge&logo=sqlite)

## 📄 Sobre o Projeto

O **MacFridge AI** é uma API RESTful desenvolvida em Java com Spring Boot, projetada para gerenciar o estoque de alimentos de uma geladeira e combater o desperdício. O grande diferencial da aplicação é a sua integração nativa com a Inteligência Artificial (**Google Gemini API**), atuando como um "Chef Virtual" que analisa os ingredientes salvos no banco de dados e gera receitas precisas em tempo real.

O projeto foi construído focando em boas práticas de engenharia de software, utilizando **Spring WebFlux (`WebClient`)** para consumir a API externa da inteligência artificial de forma **reativa e não-bloqueante**, garantindo que a aplicação se mantenha performática e escalável mesmo durante o processamento da IA.

## 🚀 Funcionalidades

- **Gestão de Estoque (CRUD):** Endpoints completos para criar, listar, atualizar e deletar ingredientes, controlando categoria, quantidade e data de validade.
- **Integração com IA Generativa:** Consumo da API do Google Gemini (modelo Flash) para ler o banco de dados e retornar sugestões culinárias personalizadas.
- **Arquitetura Reativa:** Utilização de `Mono` e fluxos assíncronos via WebFlux para evitar o bloqueio de threads durante as requisições HTTP externas.
- **Isolamento de Responsabilidades:** Código estruturado em camadas (Controllers, Services, Models e Repositories) seguindo os padrões do ecossistema Spring.

## 🛠 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA** (Persistência e mapeamento ORM)
- **Spring WebFlux** (WebClient para requisições HTTP assíncronas)
- **Google Gemini 2.5 Flash API** (Inteligência Artificial)
- **H2 Database / SQL** (Banco de dados relacional em memória)
- **Maven** (Gerenciamento de dependências e build)

## 🔗 Endpoints da API

A aplicação roda exclusivamente de forma local. Para interagir com a API, recomendo o uso do **Postman** ou **Insomnia** acessando a URL base: `http://localhost:8080`.

Abaixo estão as rotas disponíveis para requisição:

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/food` | Adiciona um novo alimento ao banco de dados (Envie JSON no body) |
| `GET` | `/food` | Retorna a lista de todos os alimentos registrados |
| `PUT` | `/food/{id}` | Atualiza as informações de um alimento existente |
| `DELETE` | `/food/{id}` | Remove um alimento do estoque pelo seu ID |
| `GET` | `/generateRaw` | **[IA]** Analisa o estoque e retorna um fluxo com a receita gerada pelo Gemini |

## ⚙️ Como Rodar Localmente

> ⚠️ **AVISO IMPORTANTE:** Para que a funcionalidade de geração de receitas funcione, **é obrigatório possuir uma chave de API válida do Google Gemini**. Você pode gerar a sua gratuitamente no [Google AI Studio](https://aistudio.google.com/).

Siga os passos abaixo para rodar a aplicação na sua máquina:

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/DanielCScience/MacFridgeAI.git](https://github.com/DanielCScience/MacFridgeAI.git)
   cd MacFridgeAI
