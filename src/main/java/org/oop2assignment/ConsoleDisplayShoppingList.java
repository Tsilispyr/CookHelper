package org.oop2assignment;

import java.util.List;

public class ConsoleDisplayShoppingList extends AbstractShoppingListDisplay {

    protected ConsoleDisplayShoppingList(ShoppingList shoppingList) {
        super(shoppingList);
    }

    protected void displayHeader() {
        System.out.println("\nShopping List:");
    }

    // Εμφάνιση λίστας αγορών με πολλαπλά επίπεδα χειρισμού σφαλμάτων για αποφυγή crashes
    protected void displayIngredients() {
        try {
            List<Ingredient> displayShoppingList = shoppingList.createShoppingList();
            if (displayShoppingList == null || displayShoppingList.isEmpty()) {
                System.out.println("\nShopping List is empty!");
                return;
            }

            try {
                // Εμφάνιση κάθε υλικού με χειρισμό null για αποφυγή NullPointerException
                displayShoppingList.forEach(ingredient -> {
                    if (ingredient != null) {
                        System.out.println("  - " + ingredient.getName() + ": " +
                                ingredient.getDisplayString());
                    }
                });
            } catch (NullPointerException e) {
                System.err.println("Error: Some ingredients are not properly formatted");
                System.err.println("Details: " + e.getMessage());
            }

        } catch (Exception e) {
            System.err.println("Error creating shopping list: " + e.getMessage());
        }
    }

    protected void displayFooter() {
        System.out.println("\nEnd of Shopping List");
    }
}