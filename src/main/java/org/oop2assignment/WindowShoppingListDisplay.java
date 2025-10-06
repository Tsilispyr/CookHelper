package org.oop2assignment;

import javax.swing.*;
import java.util.List;

public class WindowShoppingListDisplay extends AbstractShoppingListDisplay {
    private final StringBuilder display;
    private final JTextArea displayArea;

    public WindowShoppingListDisplay(ShoppingList shoppingList, JTextArea displayArea) {
        super(shoppingList);
        this.displayArea = displayArea;
        this.display = new StringBuilder();
    }

    @Override
    protected void displayHeader() {
        // Clear both StringBuilder and display area before starting new display
        display.setLength(0);
        displayArea.setText("");
        display.append("Shopping List\n");
        display.append("=============\n\n");
    }

    @Override
    protected void displayIngredients() {
        try {
            List<Ingredient> ingredients = shoppingList.createShoppingList();

            if (ingredients == null || ingredients.isEmpty()) {
                display.append("No ingredients in shopping list!\n");
                return;
            }

            ingredients.forEach(ingredient -> {
                if (ingredient != null) {
                    display.append("  - ").append(ingredient.getName())
                            .append(": ").append(ingredient.getDisplayString())
                            .append("\n");
                }
            });

            displayArea.setText(display.toString());

        } catch (Exception e) {
            display.append("Error creating shopping list: ").append(e.getMessage());
        }
    }

    @Override
    protected void displayFooter() {
        display.append("\n=============\n");
        display.append("End of Shopping List\n");

        // Update display area with complete content
        displayArea.setText(display.toString());
        displayArea.setCaretPosition(0);
    }
}