package com.cgi.app.recipe.utils;

import com.cgi.app.common.constants.AppConstants;
import com.cgi.app.recipe.model.Recipe;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.List;

public class JsonLoaderUtils {
    public static List<Recipe> loadRecipes() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream =
                    JsonLoaderUtils.class.getResourceAsStream("/receipe.json");
            return mapper.readValue(
                    inputStream,
                    new TypeReference<List<Recipe>>() {}
            );
        } catch (Exception e) {
            throw new RuntimeException(AppConstants.RECIPE_FROM_JSON_FAILURE_MSG, e);
        }
    }
}
