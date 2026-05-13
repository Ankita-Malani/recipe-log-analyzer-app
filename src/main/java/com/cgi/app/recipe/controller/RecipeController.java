package com.cgi.app.recipe.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.cgi.app.common.constants.ApiStatus;
import com.cgi.app.common.constants.AppConstants;
import com.cgi.app.common.response.ApiResponse;
import com.cgi.app.recipe.model.Recipe;
import com.cgi.app.recipe.request.RecipeFilterRequest;
import com.cgi.app.recipe.service.RecipeService;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/recipes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Recipe APIs")
public class RecipeController {

    private final RecipeService recipeService;

    @GetMapping("/getAllRecipes")
    @Operation(summary = "Get all recipes")
    public ApiResponse<List<Recipe>> getAllRecipes() {
        return new ApiResponse<>(
                ApiStatus.SUCCESS.name(),
                AppConstants.RECIPES_FETCHED,
                recipeService.getAllRecipes()
        );
    }

    @PostMapping("/getRecipesByIngredients")
    @Operation(summary = "Get recipes by ingedients")
    public ApiResponse<List<Recipe>> getRecipesByIngredients(@Valid @RequestBody RecipeFilterRequest request) {
        return new ApiResponse<>(
                ApiStatus.SUCCESS.name(),
                AppConstants.FILTERED_RECIPES_FETCHED_MSG,
                recipeService.getRecipesByIngredients(request.getIngredients())
        );
    }
}
