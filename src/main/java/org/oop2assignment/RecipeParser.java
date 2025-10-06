package org.oop2assignment;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RecipeParser {
    // Μοτίβα κανονικών εκφράσεων για την αναγνώριση υλικών, σκευών και χρόνου
    private static final Pattern INGREDIENT_PATTERN = Pattern.compile("@([^{]+)(?:\\{([^}]+)\\})?");
    private static final Pattern UTENSIL_PATTERN = Pattern.compile("#([^{}]+)\\{\\}|#([^\\s,]+)");
    private static final Pattern TIME_PATTERN = Pattern.compile("~\\{(\\d+(?:\\.\\d+)?)%(\\w+)\\}");

    public static RecipeStep parseRecipeStep(String stepText) {
        if (stepText == null || stepText.trim().isEmpty()) {
            throw new IllegalArgumentException("Step text cannot be empty");
        }

        RecipeStep step = new RecipeStep(stepText);

        parseIngredients(stepText, step);
        parseUtensils(stepText, step);
        parseCookingTimes(stepText, step);

        return step;
    }

    // Αναγνώριση και εξαγωγή υλικών από το κείμενο
    private static void parseIngredients(String text, RecipeStep step) {
        Matcher matcher = INGREDIENT_PATTERN.matcher(text);

        while (matcher.find()) {
            String ingredientName = matcher.group(1).trim();
            String quantityAndUnit = matcher.group(2);

            if (quantityAndUnit != null) {
                try {
                    String[] parts = quantityAndUnit.split("%");
                    double quantity = Double.parseDouble(parts[0].trim());
                    String unit = parts.length > 1 ? parts[1].trim() : "";

                    step.addIngredient(new Ingredient(ingredientName, quantity, unit));
                } catch (NumberFormatException e) {
                    System.err.println("Warning: Invalid quantity format for ingredient: " + ingredientName);
                    step.addIngredient(new Ingredient(ingredientName, 0, ""));
                }
            } else {
                step.addIngredient(new Ingredient(ingredientName, 0, ""));
            }
        }
    }

    private static void parseUtensils(String text, RecipeStep step) {
        Matcher matcher = UTENSIL_PATTERN.matcher(text);

        while (matcher.find()) {
            String utensilName = matcher.group(1) != null ?
                    matcher.group(1).trim() :
                    matcher.group(2).trim();
            step.addUtensil(new Utensil(utensilName));
        }
    }

    private static void parseCookingTimes(String text, RecipeStep step) {
        Matcher matcher = TIME_PATTERN.matcher(text);

        while (matcher.find()) {
            try {
                double quantity = Double.parseDouble(matcher.group(1));
                String unit = matcher.group(2);

                if (isValidTimeUnit(unit)) {
                    step.addCookingTime(new CookingTime(quantity, unit));
                } else {
                    System.err.println("Warning: Invalid time unit: " + unit);
                }
            } catch (NumberFormatException e) {
                System.err.println("Warning: Invalid time format in step");
            }
        }
    }

    private static boolean isValidTimeUnit(String unit) {
        return unit.equalsIgnoreCase("minutes") ||
                unit.equalsIgnoreCase("hours");
    }
    // Ανάλυση αρχείου συνταγής με χειρισμό κωδικοποίησης UTF-8 για ελληνικούς χαρακτήρες
 public static Recipe parseRecipeFile(File file) throws IOException {
        Recipe recipe = new Recipe(file.getName().replace(".cook", ""));
        StringBuilder currentStep = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                processRecipeLine(line, currentStep, recipe);
            }

            // Handle the last step if it exists
            if (currentStep.length() > 0) {
                addStepToRecipe(currentStep.toString(), recipe);
            }
        }

        return recipe;
    }
    // Επεξεργασία κάθε γραμμής του αρχείου και διαχωρισμός σε βήματα
    private static void processRecipeLine(String line, StringBuilder currentStep, Recipe recipe) {
        if (line.trim().isEmpty() && currentStep.length() > 0) {
            addStepToRecipe(currentStep.toString(), recipe);
            currentStep.setLength(0);
        } else if (!line.trim().isEmpty()) {
            if (currentStep.length() > 0) {
                currentStep.append(" ");
            }
            currentStep.append(line.trim());
        }
    }

    private static void addStepToRecipe(String stepText, Recipe recipe) {
        RecipeStep step = parseRecipeStep(stepText);
        recipe.addRecipeStep(step);
    }
}