package com.cgi.app.recipe.repository;

import com.cgi.app.recipe.model.Recipe;
import com.cgi.app.recipe.utils.JsonLoaderUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Repository
public class RecipeRepository {

    private List<Recipe> recipes = new ArrayList<>();

    @PostConstruct
    public void init() {
        this.recipes = JsonLoaderUtils.loadRecipes();
    }

    public List<Recipe> loadRecipes() {return recipes;}
}
