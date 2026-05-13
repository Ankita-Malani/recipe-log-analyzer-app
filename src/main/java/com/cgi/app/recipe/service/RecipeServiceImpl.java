package com.cgi.app.recipe.service;

import com.cgi.app.recipe.model.Recipe;
import com.cgi.app.recipe.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;

    @Override
    public List<Recipe> getAllRecipes() {
        return recipeRepository.loadRecipes();
    }

    @Override
    public List<Recipe> getRecipesByIngredients(List<String> ingredients) {

        List<Recipe> recipes = recipeRepository.loadRecipes();

        return recipes.stream()
                .filter(recipe ->
                        recipe.getIngredients() != null &&
                                recipe.getIngredients().stream()
                                        .map(String::toLowerCase)
                                        .collect(Collectors.toSet())
                                        .containsAll(
                                                ingredients.stream()
                                                        .map(String::toLowerCase)
                                                        .collect(Collectors.toSet())
                                        )
                )
                .sorted(Comparator.comparing(Recipe::getTitle))
                .collect(Collectors.toList());
    }
}
