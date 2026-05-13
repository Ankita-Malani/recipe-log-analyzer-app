package com.cgi.app.recipe.repository;

import com.cgi.app.recipe.model.Recipe;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class RecipeRepositoryIntegrationTest {

    @Autowired
    private RecipeRepository recipeRepository;

    @Test
    void shouldLoadRecipesFromJsonOnStartup() {
        List<Recipe> result = recipeRepository.loadRecipes();
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }
}
