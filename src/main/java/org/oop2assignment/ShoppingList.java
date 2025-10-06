package org.oop2assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class ShoppingList {

    private List<Recipe> recipes;

    public ShoppingList(Recipe recipe) {
        this.recipes = new ArrayList<>();
        this.recipes.add(recipe);
    }

    public ShoppingList(List<Recipe> recipes) {
        this.recipes = new ArrayList<>(recipes);
    }

    public void addRecipe(Recipe recipe) {
        this.recipes.add(recipe);
    }

    // Δημιουργεί συγκεντρωτική λίστα υλικών από όλες τις συνταγές
    public List<Ingredient> createShoppingList() {
        Map<String, Ingredient> ingredientMap = new HashMap<>();
        for (Recipe recipe : recipes) {
            for (Ingredient ingredient : recipe.getAllIngredients()) {
                String key = ingredient.getName() + "|" + UnitConvertor.standardizeUnit(ingredient.getUnit());
                if (ingredientMap.containsKey(key)) {
                    Ingredient existing = ingredientMap.get(key);
                    existing.setQuantity(existing.getQuantity() + ingredient.getQuantity());
                } else {
                    ingredientMap.put(key, ingredient.clone());
                }
            }
        }
        return new ArrayList<>(ingredientMap.values());
    }
}