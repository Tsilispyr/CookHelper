package org.oop2assignment;

import java.util.ArrayList;
import java.util.List;

public class RecipeStep {

    private String instruction;
    private List<Ingredient> ingredients;
    private List<Utensil> utensils;
    private List<CookingTime> cookingtimes;

    public RecipeStep(String instruction){
        this.instruction = instruction;
        this.ingredients = new ArrayList<>();
        this.utensils = new ArrayList<>();
        this.cookingtimes = new ArrayList<>();
    }

    public void addIngredient(Ingredient ingredient){
        ingredients.add(ingredient);
    }

    public void addUtensil(Utensil utensil){
        utensils.add(utensil);
    }

    public void addCookingTime(CookingTime time){
        cookingtimes.add(time);
    }

    public String getInstruction(){
        return instruction;
    }

    public List<Ingredient> getIngredients(){
        return ingredients;
    }

    public List<Utensil> getUtensils(){
        return utensils;
    }

    public List<CookingTime> getCookingTimes(){
        return cookingtimes;
    }

    // Υπολογίζει το συνολικό χρόνο του βήματος σε λεπτά
    public int getTotalStepTime() {
        int total = 0;
        for (CookingTime time : cookingtimes) {
            if (time.getUnit().equals("minutes")) {
                total += time.getQuantity();
            } else if (time.getUnit().equals("hours")) {
                total += time.getQuantity() * 60;
            }
        }
        return total;
    }
}