package org.oop2assignment;

public abstract class AbstractShoppingListDisplay {

    protected final ShoppingList shoppingList;

    protected AbstractShoppingListDisplay(ShoppingList shoppingList){
        this.shoppingList = shoppingList;
    }

    // Καθορίζει τη σειρά εμφάνισης της λίστας αγορών
    public final void displayShoppingList(){
        displayHeader();
        displayIngredients();
        displayFooter();
    }

    protected abstract void displayHeader();
    protected abstract void displayIngredients();
    protected abstract void displayFooter();
}