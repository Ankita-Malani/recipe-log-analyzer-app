describe('RecipeController', function () {

    var $controller, $rootScope, $httpBackend;

    beforeEach(module('recipeApp'));

    beforeEach(inject(function (_$controller_, _$rootScope_, _$httpBackend_) {
        $controller = _$controller_;
        $rootScope = _$rootScope_;
        $httpBackend = _$httpBackend_;
    }));

    afterEach(function () {
        $httpBackend.verifyNoOutstandingExpectation();
        $httpBackend.verifyNoOutstandingRequest();
    });

    function createController() {
        return $controller('RecipeController', {
            $scope: $rootScope.$new()
        });
    }

    it('should open and close recipe detail', function () {
        var $scope = $rootScope.$new();
        $httpBackend.expectGET('/recipes/getAllRecipes').respond(200, {
            data: { data: [] }
        });

        $controller('RecipeController', { $scope: $scope });
        $httpBackend.flush();
        var recipe = { title: 'Test Recipe' };
        $scope.viewRecipe(recipe);
        expect($scope.selectedRecipe).toBe(recipe);

        $scope.closeRecipe();
        expect($scope.selectedRecipe).toBeNull();
    });
});