package org.oop2assignment;

import javax.swing.*;
import java.util.List;

public class WindowExecDisplay extends AbstractExecDisplay {
    private final StringBuilder display;
    private final JTextArea displayArea;

    public WindowExecDisplay(Recipe recipe, JTextArea displayArea) {
        super(recipe);
        this.displayArea = displayArea;
        this.display = new StringBuilder();
    }

    @Override
    protected void displayStepNumber() {
        clearDisplay();
        display.append("Step ").append(getCurrentStepNumber())
                .append(" of ").append(getTotalSteps())
                .append("\n\n");
    }

    @Override
    protected void displayStepInstructions(RecipeStep step) {
        display.append("Instructions:\n")
                .append(step.getInstruction())
                .append("\n\n");
    }

    // Εμφάνιση υλικών του τρέχοντος βήματος με τις ποσότητες προσαρμοσμένες στον αριθμό μερίδων
    @Override
    protected void displayStepIngredients(RecipeStep step) {
        List<Ingredient> ingredients = step.getIngredients();
        if (!ingredients.isEmpty()) {
            display.append("Ingredients needed for this step:\n");
            ingredients.forEach(ingredient -> {
                if (ingredient != null) {
                    // Δημιουργία αντιγράφου για να μην επηρεάσουμε το αρχικό υλικό
                    Ingredient scaledIngredient = ingredient.clone();
                    // Προσαρμογή ποσότητας βάσει μερίδων
                    scaledIngredient.setQuantity(ingredient.getQuantity() * recipe.getServings());
                    display.append("  - ").append(scaledIngredient.getName())
                            .append(": ").append(scaledIngredient.getDisplayString())
                            .append("\n");
                }
            });
            display.append("\n");
        }
    }

    // Εμφάνιση του απαιτούμενου χρόνου για το τρέχον βήμα
    @Override
    protected void displayStepTime(RecipeStep step) {
        int time = step.getTotalStepTime();
        if (time > 0) {
            display.append("Time required: ").append(time).append(" minutes\n");
        }

        // Ενημέρωση του παραθύρου και μετακίνηση στην αρχή του κειμένου
        displayArea.setText(display.toString());
        displayArea.setCaretPosition(0);
    }

    @Override
    protected void clearDisplay() {
        display.setLength(0);
        displayArea.setText("");
    }
}