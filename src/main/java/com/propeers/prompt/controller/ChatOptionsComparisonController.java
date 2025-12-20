package com.propeers.prompt.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/chef")
public class ChatOptionsComparisonController {

    private final ChatClient chatClient;

    public ChatOptionsComparisonController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/recipe")
    public RecipeComparison compareRecipe(@RequestParam(value = "dish", defaultValue = "Pasta") String dish) {
        String prompt = "Give me a recipe for " + dish;

        // Model A: Deterministic (Temperature 0.0)
        String deterministic = chatClient.prompt()
                .user(prompt)
                .options(OpenAiChatOptions.builder()
                        .temperature(0.0)
                        .build())
                .call()
                .content();

        // Model B: Creative (Temperature 1.2, Presence Penalty 1.5)
        String creative = chatClient.prompt()
                .user(prompt)
                .options(OpenAiChatOptions.builder()
                        .temperature(1.2)
                        .presencePenalty(1.5)
                        .build())
                .call()
                .content();

        return new RecipeComparison(dish, deterministic, creative);
    }

    @GetMapping("stream/recipe")
    public Flux<String> compareRecipeStream(
            @RequestParam(value = "dish", defaultValue = "Pasta") String dish) {
        String prompt = "Give me a recipe for " + dish;

        // // Model A: Deterministic (Temperature 0.0)
        // Flux<String> deterministic = chatClient.prompt()
        // .user(prompt)
        // .options(OpenAiChatOptions.builder()
        // .temperature(0.0)
        // .build())
        // // .call()
        // .stream()
        // .content();

        // Model B: Creative (Temperature 1.2, Presence Penalty 1.5)
        Flux<String> creative = chatClient.prompt()
                .user(prompt)
                .options(OpenAiChatOptions.builder()
                        .temperature(1.2)
                        .presencePenalty(1.5)
                        .build())
                // .call()
                .stream()
                .content();

        return creative;
    }

    public record RecipeComparison(String dish, String deterministic, String creative) {
    }

}
