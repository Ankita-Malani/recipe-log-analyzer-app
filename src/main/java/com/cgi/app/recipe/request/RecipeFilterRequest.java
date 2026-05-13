package com.cgi.app.recipe.request;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class RecipeFilterRequest {

    @NotEmpty(message = "Ingredients list cannot be empty")
    private List<String> ingredients;
}
