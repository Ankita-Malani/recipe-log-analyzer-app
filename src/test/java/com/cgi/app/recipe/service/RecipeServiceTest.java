package com.cgi.app.recipe.service;

import com.cgi.app.recipe.model.Recipe;
import com.cgi.app.recipe.repository.RecipeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RecipeServiceTest {

    @InjectMocks
    private RecipeServiceImpl recipeService;

    @Mock
    private RecipeRepository recipeRepository;

    private List<Recipe> mockRecipes;

    @BeforeEach
    void setUp() {

        Recipe recipe1 = new Recipe("Chicken Pasta", "http://pasta.com/pasta", Arrays.asList("onions", "garlic", "chicken"), "pasta.jpg");
        Recipe recipe2 = new Recipe("Mushroom Soup", "http://soup.com/soup", Arrays.asList("onions", "mushrooms"), "soup.jpg");
        Recipe recipe3 = new Recipe("Veg Rice", "http://rice.com/rice", Arrays.asList("rice", "onions"), "rice.jpg");
        mockRecipes = Arrays.asList(recipe1, recipe2, recipe3);
    }

    @Test
    void shouldReturnAllRecipes() {
        when(recipeRepository.loadRecipes())
                .thenReturn(mockRecipes);
        List<Recipe> result = recipeService.getAllRecipes();

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("Chicken Pasta", result.get(0).getTitle());
    }

    @Test
    void shouldReturnRecipesBySingleIngredient() {

        when(recipeRepository.loadRecipes())
                .thenReturn(mockRecipes);
        List<Recipe> result = recipeService.getRecipesByIngredients(
                        Arrays.asList("onions"));
        assertNotNull(result);
        assertEquals(3, result.size());
    }

    @Test
    void shouldReturnRecipesByMultipleIngredients() {
        when(recipeRepository.loadRecipes()).thenReturn(mockRecipes);
        List<Recipe> result = recipeService.getRecipesByIngredients(
                        Arrays.asList("onions", "mushrooms"));
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Mushroom Soup", result.get(0).getTitle());
    }

    @Test
    void shouldReturnEmptyListWhenIngredientNotFound() {
        when(recipeRepository.loadRecipes())
                .thenReturn(mockRecipes);
        List<Recipe> result = recipeService.getRecipesByIngredients(
                        Arrays.asList("beef"));
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldIgnoreCaseWhenFilteringIngredients() {
        when(recipeRepository.loadRecipes())
                .thenReturn(mockRecipes);
        List<Recipe> result = recipeService.getRecipesByIngredients(
                        Arrays.asList("OnIoNs"));
        assertEquals(3, result.size());
    }

    @Test
    void shouldReturnSortedRecipesAlphabetically() {
        when(recipeRepository.loadRecipes()).thenReturn(mockRecipes);
        List<Recipe> result = recipeService.getRecipesByIngredients(
                        Arrays.asList("onions"));
        assertEquals("Chicken Pasta", result.get(0).getTitle());
        assertEquals("Mushroom Soup", result.get(1).getTitle());
        assertEquals("Veg Rice", result.get(2).getTitle());
    }

    @Test
    void shouldReturnEmptyListWhenRepositoryReturnsEmpty() {
        when(recipeRepository.loadRecipes()).thenReturn(Collections.emptyList());
        List<Recipe> result = recipeService.getRecipesByIngredients(
                        Arrays.asList("onions"));
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldHandleNullIngredientsInRecipe() {
        Recipe recipe = new Recipe(
                "Null Recipe",
                "url",
                null,
                "img"
        );

        when(recipeRepository.loadRecipes()).thenReturn(Arrays.asList(recipe));
        List<Recipe> result = recipeService.getRecipesByIngredients(
                        Arrays.asList("onions"));
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
