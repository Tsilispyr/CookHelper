package org.oop2assignment;

import java.util.List;

public class ConsoleDisplayRecipe extends AbstractRecipeDisplay {

    public ConsoleDisplayRecipe(Recipe recipe) {
        super(recipe);
    }

    protected void displayRecipeName() {
        System.out.println("Recipe: " + recipe.getName());
    }

    protected void displayTotalTime() {
        System.out.println("\nTotal Time: " + formatTime(recipe.getTotalInMinutes()));
    }

    // Εμφανίζει συγκεντρωτικά τα υλικά της συνταγής
    protected void displayIngredients() {
        System.out.println("\nIngredients:");
        List<Ingredient> displayIngredient = recipe.getAllIngredients();
        displayIngredient.forEach(ingredient ->
                System.out.println("  - " + ingredient.getName() + ": " +
                        ingredient.getDisplayString()));
    }

    protected void displayUtensils() {
        System.out.println("\nUtensils:");
        List<Utensil> displayUtensils = recipe.getAllUtensils();
        displayUtensils.forEach(utensil -> System.out.println("  - " + utensil.getName()));
    }

    // Εμφανίζει αναλυτικά κάθε βήμα με τα υλικά και το χρόνο του
    protected void displayAllSteps() {
        System.out.println("\nSteps:");
        int stepCount = 1;
        for (RecipeStep step : recipe.getRecipeSteps()) {
            System.out.println(stepCount++ + ". " + step.getInstruction());

            List<Ingredient> stepIngredients = step.getIngredients();
            if (!stepIngredients.isEmpty()) {
                System.out.println("  Ingredients for this step:");
                stepIngredients.forEach(ingredient -> {
                    if (ingredient != null) {
                        Ingredient scaledIngredient = ingredient.clone();
                        scaledIngredient.setQuantity(ingredient.getQuantity() * recipe.getServings());
                        System.out.println("  - " + scaledIngredient.getName() + ": " +
                                scaledIngredient.getDisplayString());
                    }
                });
            }

            int time = step.getTotalStepTime();
            if (time > 0) {
                System.out.println("  Time: " + time + " minutes");
            }
            System.out.println();
        }
    }
}