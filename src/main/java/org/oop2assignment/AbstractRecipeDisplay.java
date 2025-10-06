package org.oop2assignment;

public abstract class AbstractRecipeDisplay {
    protected final Recipe recipe;

    protected AbstractRecipeDisplay(Recipe recipe){
        this.recipe = recipe;
    }

    // Κεντρική μέθοδος που καθορίζει τη σειρά εμφάνισης των στοιχείων της συνταγής
    public final void displayRecipe(){
        displayRecipeName();
        displayIngredients();
        displayUtensils();
        displayTotalTime();
        displayAllSteps();
    }

    protected abstract void displayRecipeName();
    protected abstract void displayIngredients();
    protected abstract void displayUtensils();
    protected abstract void displayTotalTime();
    protected abstract void displayAllSteps();

    // Βοηθητική μέθοδος για τη μετατροπή λεπτών σε ώρες όταν ξεπερνούν τα 70 λεπτά
    protected String formatTime(int minutes) {
        if (minutes <= 70) {
            return minutes + " minutes";
        }
        return String.format("%.1f hours", minutes / 60.0);
    }
}