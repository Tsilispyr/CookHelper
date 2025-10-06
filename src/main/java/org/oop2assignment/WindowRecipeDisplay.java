package org.oop2assignment;

import javax.swing.*;
import java.util.List;

public class WindowRecipeDisplay extends AbstractRecipeDisplay {
    private final StringBuilder display;
    private final JTextArea displayArea;

    public WindowRecipeDisplay(Recipe recipe, JTextArea displayArea) {
        super(recipe);
        this.displayArea = displayArea;
        this.display = new StringBuilder();
    }

    @Override
    protected void displayRecipeName() {
        display.setLength(0);
        displayArea.setText("");
        display.append("Recipe: ").append(recipe.getName()).append("\n\n");
    }

    @Override
    protected void displayIngredients() {
        display.append("Ingredients:\n");
        List<Ingredient> ingredients = recipe.getAllIngredients();
        ingredients.forEach(ingredient ->
                display.append("  - ").append(ingredient.getName())
                        .append(": ").append(ingredient.getDisplayString())
                        .append("\n")
        );
        display.append("\n");
    }

    @Override
    protected void displayUtensils() {
        display.append("Utensils:\n");
        List<Utensil> utensils = recipe.getAllUtensils();
        utensils.forEach(utensil ->
                display.append("  - ").append(utensil.getName()).append("\n")
        );
        display.append("\n");
    }

    @Override
    protected void displayTotalTime() {
        display.append("Total Time: ")
                .append(formatTime(recipe.getTotalInMinutes()))
                .append("\n\n");
    }

    @Override
    protected void displayAllSteps() {
        display.append("Steps:\n");
        List<RecipeStep> steps = recipe.getRecipeSteps();

        for (int i = 0; i < steps.size(); i++) {
            RecipeStep step = steps.get(i);
            display.append(i + 1).append(". ").append(step.getInstruction()).append("\n");

            List<Ingredient> stepIngredients = step.getIngredients();
            if (!stepIngredients.isEmpty()) {
                display.append("   Ingredients for this step:\n");
                stepIngredients.forEach(ingredient -> {
                    if (ingredient != null) {
                        Ingredient scaledIngredient = ingredient.clone();
                        scaledIngredient.setQuantity(ingredient.getQuantity() * recipe.getServings());
                        display.append("   - ").append(scaledIngredient.getName())
                                .append(": ").append(scaledIngredient.getDisplayString())
                                .append("\n");
                    }
                });
            }

            int time = step.getTotalStepTime();
            if (time > 0) {
                display.append("   Time: ").append(time).append(" minutes\n");
            }
            display.append("\n");
        }


        displayArea.setText(display.toString());
        displayArea.setCaretPosition(0);
    }
}