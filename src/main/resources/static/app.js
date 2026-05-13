var app = angular.module('recipeApp', []);

app.factory('RecipeService', function ($http) {
    return {
        getAllRecipes: function () {
            return $http.get('/recipes/getAllRecipes');
        },
        getRecipesByIngredients: function (ingredients) {
            return $http.post('/recipes/getRecipesByIngredients', {
                ingredients: ingredients
            });
        }
    };
});

app.controller('RecipeController', function ($scope, RecipeService) {

    $scope.recipes = [];
    $scope.ingredients = [];
    $scope.selectedIngredients = [];
    $scope.selectedRecipe = null;

    $scope.init = function () {
        RecipeService.getAllRecipes()
            .then(function (response) {
                $scope.recipes = response.data.data;

                var uniqueIngredients = [];
                angular.forEach($scope.recipes, function (recipe) {
                    angular.forEach(recipe.ingredients, function (ingredient) {
                        if (uniqueIngredients.indexOf(ingredient) === -1) {
                            uniqueIngredients.push(ingredient);
                        }
                    });
                });

                $scope.ingredients = uniqueIngredients.sort();
            })
            .catch(function (error) {
                console.error("Error loading recipes:", error);
            });
    };

    $scope.loadRecipes = function () {
        RecipeService.getAllRecipes()
            .then(function (response) {
                $scope.recipes = response.data.data;
            })
            .catch(function (error) {
                console.error(error);
            });
    };

    $scope.filterRecipes = function () {
        RecipeService.getRecipesByIngredients($scope.selectedIngredients)
            .then(function (response) {
                $scope.recipes = response.data.data;
            })
            .catch(function (error) {
                console.error(error);
            });
    };

    $scope.viewRecipe = function (recipe) {
        $scope.selectedRecipe = recipe;
    };

    $scope.closeRecipe = function () {
        $scope.selectedRecipe = null;
    };

    $scope.init();
});