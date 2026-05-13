package com.cgi.app.recipe.controller;

import com.cgi.app.common.constants.ApiStatus;
import com.cgi.app.recipe.request.RecipeFilterRequest;
import com.cgi.app.recipe.model.Recipe;
import com.cgi.app.recipe.service.RecipeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RecipeController.class)
public class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RecipeService recipeService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Should return all recipes successfully")
    void shouldReturnAllRecipes() throws Exception {

        List<Recipe> recipes = Arrays.asList(
                new Recipe(
                        "Pasta",
                        "https://recipe.com/pasta",
                        Arrays.asList("onions", "garlic"),
                        "image.jpg"
                )
        );

        when(recipeService.getAllRecipes()).thenReturn(recipes);

        mockMvc.perform(get("/recipes/getAllRecipes")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status")
                        .value(ApiStatus.SUCCESS.name()))
                .andExpect(jsonPath("$.data[0].title")
                        .value("Pasta"))
                .andExpect(jsonPath("$.data[0].ingredients[0]")
                        .value("onions"));
    }

    @Test
    @DisplayName("Should filter recipes by ingredients successfully")
    void shouldFilterRecipesByIngredients() throws Exception {

        RecipeFilterRequest request = new RecipeFilterRequest();
        request.setIngredients(Arrays.asList("onions"));
        List<Recipe> filteredRecipes = Arrays.asList(
                new Recipe(
                        "Onion Pasta",
                        "https://recipe.com/onion-pasta",
                        Arrays.asList("onions", "garlic"),
                        "image.jpg"
                )
        );

        when(recipeService.getRecipesByIngredients(anyList()))
                .thenReturn(filteredRecipes);

        mockMvc.perform(post("/recipes/getRecipesByIngredients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status")
                        .value(ApiStatus.SUCCESS.name()))
                .andExpect(jsonPath("$.data[0].title")
                        .value("Onion Pasta"));
    }

    @Test
    @DisplayName("Should return bad request when ingredients are empty")
    void shouldReturnBadRequestWhenIngredientsEmpty() throws Exception {

        RecipeFilterRequest request = new RecipeFilterRequest();
        request.setIngredients(Collections.emptyList());

        mockMvc.perform(post("/recipes/getRecipesByIngredients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Should return internal server error when service throws exception")
    void shouldHandleInternalServerError() throws Exception {

        RecipeFilterRequest request = new RecipeFilterRequest();
        request.setIngredients(Arrays.asList("onions"));

        when(recipeService.getRecipesByIngredients(anyList()))
                .thenThrow(new RuntimeException("Unexpected error"));

        mockMvc.perform(post("/recipes/getRecipesByIngredients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isInternalServerError());
    }
}
