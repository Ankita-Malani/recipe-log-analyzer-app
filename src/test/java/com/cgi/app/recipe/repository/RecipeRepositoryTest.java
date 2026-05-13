package com.cgi.app.recipe.repository;

import com.cgi.app.recipe.model.Recipe;
import com.cgi.app.recipe.utils.JsonLoaderUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

@ExtendWith(MockitoExtension.class)
public class RecipeRepositoryTest {

    @InjectMocks
    private RecipeRepository reciperepository;

    @Test
    void shouldLoadRecipesOnInit() {
        try (MockedStatic<JsonLoaderUtils> mocked = mockStatic(JsonLoaderUtils.class)) {
            List<Recipe> mockData = Arrays.asList(
                    new Recipe("Pasta", "url", Arrays.asList("onions"), "img")
            );
            mocked.when(JsonLoaderUtils::loadRecipes).thenReturn(mockData);
            reciperepository.init();
            List<Recipe> result = reciperepository.loadRecipes();
            assertNotNull(result);
            assertEquals(1, result.size());
            assertEquals("Pasta", result.get(0).getTitle());
        }
    }

    @Test
    void shouldReturnEmptyListWhenNoData() {
        try (MockedStatic<JsonLoaderUtils> mocked = mockStatic(JsonLoaderUtils.class)) {
            mocked.when(JsonLoaderUtils::loadRecipes).thenReturn(Arrays.asList());
            reciperepository.init();
            List<Recipe> result = reciperepository.loadRecipes();
            assertNotNull(result);
            assertTrue(result.isEmpty());
        }
    }

    @Test
    void testNullHandling() {
        try (MockedStatic<JsonLoaderUtils> mocked = mockStatic(JsonLoaderUtils.class)) {
            mocked.when(JsonLoaderUtils::loadRecipes).thenReturn(null);
            reciperepository.init();
            List<Recipe> result = reciperepository.loadRecipes();
            assertNull(result);
        }
    }
}
