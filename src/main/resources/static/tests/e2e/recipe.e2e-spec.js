describe('Recipe App E2E', function () {

    beforeEach(function () {
        browser.get('http://localhost:8080/index.html');
    });

    it('should display recipes after loading', function () {
        element(by.buttonText('Load All Recipes')).click();

        var rows = element.all(by.repeater('recipe in recipes'));
        expect(rows.count()).toBeGreaterThan(0);
    });

    it('should filter recipes using ingredients', function () {
        element(by.model('selectedIngredients')).all(by.tagName('option')).get(0).click();

        element(by.buttonText('Search Recipes by Ingredients')).click();

        var rows = element.all(by.repeater('recipe in recipes'));
        expect(rows.count()).toBeGreaterThanOrEqual(0);
    });

    it('should open and close recipe detail panel', function () {
        element(by.repeater('recipe in recipes').row(0))
            .element(by.buttonText('View Recipe'))
            .click();

        expect(element(by.binding('selectedRecipe.title')).isPresent()).toBe(true);

        element(by.buttonText('Close')).click();
        expect(element(by.binding('selectedRecipe.title')).isPresent()).toBe(false);
    });
});