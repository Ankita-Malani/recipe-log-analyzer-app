package com.cgi.app.recipe.service;

import com.cgi.app.recipe.model.Recipe;

import java.util.List;

public interface RecipeService {

    List<Recipe> getAllRecipes();
    List<Recipe> getRecipesByIngredients(List<String> ingredients);

}
