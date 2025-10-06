package org.oop2assignment;

public abstract class AbstractExecDisplay {
    // Η συνταγή που θα εμφανιστεί
    protected final Recipe recipe;
    // Το τρέχον βήμα που εμφανίζεται
    protected int currentStep;

    protected AbstractExecDisplay(Recipe recipe) {
        this.recipe = recipe;
        this.currentStep = 0;
    }

    // Template μέθοδος που καθορίζει την ακολουθία εμφάνισης των βημάτων της συνταγής
    // Χρησιμοποιεί το Template Method Pattern για να ορίσει τη δομή του αλγορίθμου
    public final void displayStep() {
        if (currentStep < recipe.getRecipeSteps().size()) {
            RecipeStep step = recipe.getRecipeSteps().get(currentStep);
            displayStepNumber();
            displayStepInstructions(step);
            displayStepIngredients(step);
            displayStepTime(step);
        }
    }

    // Αφηρημένες μέθοδοι που πρέπει να υλοποιηθούν από τις υποκλάσεις
    // για να καθορίσουν πώς θα εμφανίζεται το κάθε μέρος του βήματος
    protected abstract void displayStepNumber();
    protected abstract void displayStepInstructions(RecipeStep step);
    protected abstract void displayStepIngredients(RecipeStep step);
    protected abstract void displayStepTime(RecipeStep step);
    protected abstract void clearDisplay();

    // Έλεγχος για την ύπαρξη επόμενου βήματος στη συνταγή
    public boolean hasNextStep() {
        return currentStep < recipe.getRecipeSteps().size() - 1;
    }

    // Έλεγχος για την ύπαρξη προηγούμενου βήματος στη συνταγή
    public boolean hasPreviousStep() {
        return currentStep > 0;
    }

    // Μετακίνηση στο επόμενο βήμα εάν υπάρχει
    public void nextStep() {
        if (hasNextStep()) {
            currentStep++;
        }
    }

    // Μετακίνηση στο προηγούμενο βήμα εάν υπάρχει
    public void previousStep() {
        if (hasPreviousStep()) {
            currentStep--;
        }
    }

    // Επιστρέφει τον αριθμό του τρέχοντος βήματος (1-based για εμφάνιση στο χρήστη)
    public int getCurrentStepNumber() {
        return currentStep + 1;
    }

    // Επιστρέφει το συνολικό αριθμό βημάτων της συνταγής
    public int getTotalSteps() {
        return recipe.getRecipeSteps().size();
    }
}