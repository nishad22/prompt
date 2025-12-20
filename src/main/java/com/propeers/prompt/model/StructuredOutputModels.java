package com.propeers.prompt.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;
import java.util.Map;

public class StructuredOutputModels {

    /**
     * Represents a book recommendation with detailed information
     */
    public record BookRecommendation(
            @JsonPropertyDescription("The title of the book") String title,

            @JsonPropertyDescription("The author of the book") String author,

            @JsonPropertyDescription("The genre of the book") String genre,

            @JsonPropertyDescription("Rating out of 5") Double rating,

            @JsonPropertyDescription("A brief summary of the book") String summary) {
    }

    /**
     * Represents a single movie
     */
    public record Movie(
            @JsonPropertyDescription("The title of the movie") String title,

            @JsonPropertyDescription("The year the movie was released") Integer year,

            @JsonPropertyDescription("The director of the movie") String director,

            @JsonPropertyDescription("The genre of the movie") String genre,

            @JsonPropertyDescription("Rating out of 10") Double rating) {
    }

    /**
     * Wrapper for a list of movies
     */
    public record MovieList(
            @JsonPropertyDescription("List of movie recommendations") List<Movie> movies) {
    }

    /**
     * Represents a recipe with ingredients and instructions
     */
    public record Recipe(
            @JsonPropertyDescription("The name of the recipe") String name,

            @JsonPropertyDescription("Cuisine type (e.g., Italian, Chinese, Mexican)") String cuisine,

            @JsonPropertyDescription("Preparation time in minutes") Integer prepTimeMinutes,

            @JsonPropertyDescription("Cooking time in minutes") Integer cookTimeMinutes,

            @JsonPropertyDescription("Number of servings") Integer servings,

            @JsonPropertyDescription("List of ingredients with quantities") List<String> ingredients,

            @JsonPropertyDescription("Step-by-step cooking instructions") List<String> instructions,

            @JsonPropertyDescription("Difficulty level: Easy, Medium, or Hard") String difficulty) {
    }

    /**
     * Represents a product catalog organized by categories
     */
    public record ProductCatalog(
            @JsonPropertyDescription("Map of category names to lists of product names") Map<String, List<String>> categories) {
    }

    /**
     * Represents a person with contact information
     */
    public record Person(
            @JsonPropertyDescription("Full name of the person") String name,

            @JsonPropertyDescription("Email address") String email,

            @JsonPropertyDescription("Phone number") String phone,

            @JsonPropertyDescription("City of residence") String city,

            @JsonPropertyDescription("Country of residence") String country) {
    }

    /**
     * Wrapper for a list of people
     */
    public record PeopleList(
            @JsonPropertyDescription("List of people") List<Person> people) {
    }
}
