package com.propeers.prompt.controller;

import com.propeers.prompt.model.StructuredOutputModels.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * Controller to showcase Spring AI's StructuredOutputConverter functionality.
 * Demonstrates converting LLM responses into structured Java objects, lists,
 * and maps.
 */
@RestController
@RequestMapping("/api/v1/structured")
public class StructuredOutputController {

    private final ChatClient chatClient;

    public StructuredOutputController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * Get a book recommendation as a structured BookRecommendation object.
     * Example: /api/v1/structured/book?genre=science-fiction
     */
    @GetMapping("/book")
    public BookRecommendation getBookRecommendation(
            @RequestParam(value = "genre", defaultValue = "fiction") String genre) {

        BeanOutputConverter<BookRecommendation> converter = new BeanOutputConverter<>(BookRecommendation.class);

        String prompt = String.format(
                "Recommend a popular %s book. Provide the title, author, genre, rating (out of 5), and a brief summary.",
                genre);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(converter);
    }

    /**
     * Get a list of movie recommendations as structured Movie objects.
     * Example: /api/v1/structured/movies?genre=action&count=3
     */
    @GetMapping("/movies")
    public MovieList getMovieRecommendations(
            @RequestParam(value = "genre", defaultValue = "action") String genre,
            @RequestParam(value = "count", defaultValue = "5") int count) {

        BeanOutputConverter<MovieList> converter = new BeanOutputConverter<>(MovieList.class);

        String prompt = String.format(
                "Recommend %d popular %s movies. For each movie, provide the title, year, director, genre, and rating (out of 10).",
                count, genre);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(converter);
    }

    /**
     * Get a recipe as a structured Recipe object with ingredients and instructions.
     * Example: /api/v1/structured/recipe?dish=pasta carbonara
     */
    @GetMapping("/recipe")
    public Recipe getRecipe(
            @RequestParam(value = "dish", defaultValue = "pasta") String dish) {

        BeanOutputConverter<Recipe> converter = new BeanOutputConverter<>(Recipe.class);

        String prompt = String.format(
                "Provide a detailed recipe for %s. Include the cuisine type, prep time, cook time, servings, " +
                        "a list of ingredients with quantities, step-by-step instructions, and difficulty level.",
                dish);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(converter);
    }

    /**
     * Get a product catalog as a Map of categories to product lists.
     * Example: /api/v1/structured/products?category=electronics
     */
    @GetMapping("/products")
    public ProductCatalog getProductCatalog(
            @RequestParam(value = "category", defaultValue = "electronics") String category) {

        BeanOutputConverter<ProductCatalog> converter = new BeanOutputConverter<>(ProductCatalog.class);

        String prompt = String.format(
                "Create a product catalog for %s. Organize products into 3-4 subcategories, " +
                        "with 4-5 product names in each subcategory. Return as a map of category names to product lists.",
                category);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(converter);
    }

    /**
     * Get a list of famous people in a specific field.
     * Example: /api/v1/structured/people?field=science&count=3
     */
    @GetMapping("/people")
    public PeopleList getFamousPeople(
            @RequestParam(value = "field", defaultValue = "science") String field,
            @RequestParam(value = "count", defaultValue = "5") int count) {

        BeanOutputConverter<PeopleList> converter = new BeanOutputConverter<>(PeopleList.class);

        String prompt = String.format(
                "List %d famous people in the field of %s. For each person, provide their full name, " +
                        "a fictional email address, phone number, city, and country. Make the contact details realistic but fictional.",
                count, field);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(converter);
    }

    /**
     * Demonstrates raw Map output - getting a simple key-value map.
     * Example: /api/v1/structured/facts?topic=space
     */
    @GetMapping("/facts")
    public Map<String, String> getInterestingFacts(
            @RequestParam(value = "topic", defaultValue = "science") String topic,
            @RequestParam(value = "count", defaultValue = "5") int count) {

        String prompt = String.format(
                "Provide %d interesting facts about %s. Return as a JSON object where keys are 'fact1', 'fact2', etc., "
                        +
                        "and values are the fact descriptions.",
                count, topic);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(new ParameterizedTypeReference<Map<String, String>>() {
                });
    }

    /**
     * Demonstrates List<String> output - getting a simple list.
     * Example: /api/v1/structured/tips?topic=productivity&count=5
     */
    @GetMapping("/tips")
    public List<String> getTips(
            @RequestParam(value = "topic", defaultValue = "productivity") String topic,
            @RequestParam(value = "count", defaultValue = "5") int count) {

        String prompt = String.format(
                "Provide %d practical tips for improving %s. Return as a JSON array of strings.",
                count, topic);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(new ParameterizedTypeReference<List<String>>() {
                });
    }
}
