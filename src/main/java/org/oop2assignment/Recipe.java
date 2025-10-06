package org.oop2assignment;

import java.util.*;

public class Recipe {
    private String name;
    private List<RecipeStep> recipeStepList;
    private int servings=1;

    public Recipe(String name) {
        this.name = name;
        recipeStepList = new ArrayList<>();
    }

    public void addRecipeStep(RecipeStep step) {
        recipeStepList.add(step);
    }

    public String getName() {
        return name;
    }

    // Συλλογή μοναδικών σκευών από όλα τα βήματα με χρήση HashSet για αποφυγή διπλότυπων
    public List<Utensil> getAllUtensils() {
        Set<Utensil> UniqUtensils = new HashSet<>();
        for (RecipeStep step : recipeStepList) {
            UniqUtensils.addAll(step.getUtensils());
        }
        return new ArrayList<>(UniqUtensils);
    }

    public List<RecipeStep> getRecipeSteps() {
        return recipeStepList;
    }

    public int getTotalInMinutes() {
        int total = 0;
        for (RecipeStep step : recipeStepList) {
            total += step.getTotalStepTime();
        }
        return total;
    }

    public double getTotalInHours() {
        return getTotalInMinutes() / 60.0;
    }

    // Συγκεντρώνει όλα τα υλικά από όλα τα βήματα, συνδυάζει τις ποσότητες για ίδια υλικά
    // και εφαρμόζει τον πολλαπλασιαστή μερίδων
    public List<Ingredient> getAllIngredients() {
        Map<String, Ingredient> ingredientMap = new HashMap<>();

        for (RecipeStep step : recipeStepList) {
            for (Ingredient stepIngredient : step.getIngredients()) {
                // Δημιουργία μοναδικού κλειδιού συνδυάζοντας όνομα και τυποποιημένη μονάδα μέτρησης
                String key = stepIngredient.getName() + "|" + UnitConvertor.standardizeUnit(stepIngredient.getUnit());

                if (ingredientMap.containsKey(key)) {
                    Ingredient existingIngredient = ingredientMap.get(key);
                    double newQuantity = existingIngredient.getQuantity() + stepIngredient.getQuantity();
                    existingIngredient.setQuantity(newQuantity);
                } else {
                    ingredientMap.put(key, stepIngredient.clone());
                }
            }
        }

        // Εφαρμογή πολλαπλασιαστή μερίδων στις τελικές ποσότητες
        for (Ingredient ingredient : ingredientMap.values()) {
            ingredient.setQuantity(ingredient.getQuantity() * servings);
        }

        return new ArrayList<>(ingredientMap.values());
    }

    public void setServings(int servings) {
        if (servings < 1) {
            throw new IllegalArgumentException("Servings must be at least 1");
        }
        this.servings = servings;
    }

    public int getServings() {
        return servings;
    }
}