package org.oop2assignment;

import javax.swing.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Main {

    // Ρύθμιση κωδικοποίησης κονσόλας για σωστή εμφάνιση ελληνικών
    private static void prepareConsole() {
        try {
            new ProcessBuilder("cmd", "/c", "chcp", "65001").inheritIO().start().waitFor();
            System.setProperty("file.encoding", "UTF-8");
            System.setProperty("console.encoding", "UTF-8");
            PrintStream printStream = new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8);
            System.setOut(printStream);
        } catch (Exception e) {
            System.err.println("Warning: Could not set up console encoding: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
      prepareConsole();

        // Check if we have command line arguments
        if (args.length > 0) {
            // If we have arguments, run in command line mode
            try {
                processArguments(args);
            } catch (Exception e) {
                System.err.println("Error processing arguments: " + e.getMessage());
                displayUsage();
            }
        } else {
          // No arguments provided - launch GUI
          launchGUI();
       }
    }

    private static void launchGUI() {
        // Run the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                // Create and show our main window
                new RecipeManagerGui().setVisible(true);
            } catch (Exception e) {
                System.err.println("Error launching GUI: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    // Επεξεργασία παραμέτρων γραμμής εντολών
    private static void processArguments(String[] args) throws IOException {
        int servings = 1;

        if (args.length == 0) {
            displayUsage();
            return;
        }

        // Έλεγχος για λειτουργία λίστας αγορών
        if (args[0].equals("-list")) {
            if (args.length < 2) {
                System.err.println("Error: No recipe files specified for shopping list");
                displayUsage();
                return;
            }
            if (args[1].startsWith("-") && !args[1].equals("-list")) {
                try {
                    servings = Integer.parseInt(args[1].substring(1));
                    handleShoppingList(Arrays.copyOfRange(args, 2, args.length), servings);
                } catch (NumberFormatException e) {
                    System.err.println("Invalid serving size format: " + args[1]);
                    displayUsage();
                    return;
                }
            } else {
                handleShoppingList(Arrays.copyOfRange(args, 1, args.length), servings);
            }
        }
        // Έλεγχος για μέγεθος μερίδας
        else if (args[0].startsWith("-") && !args[0].equals("-list")) {
            try {
                servings = Integer.parseInt(args[0].substring(1));
                if (args.length < 2) {
                    System.err.println("Error: No recipe file specified");
                    displayUsage();
                    return;
                }
                handleSingleRecipe(args[1], servings);
            } catch (NumberFormatException e) {
                System.err.println("Invalid serving size format: " + args[0]);
                displayUsage();
                return;
            }
        }
        else {
            handleSingleRecipe(args[0], servings);
        }
    }

    // Διαχείριση μεμονωμένης συνταγής
    private static void handleSingleRecipe(String filename, int servings) {
        try {
            if (!new File(filename).exists()) {
                System.err.println("Error: Recipe file '" + filename + "' not found");
                return;
            }

            Recipe recipe = RecipeParser.parseRecipeFile(new File(filename));
            if (recipe != null) {
                recipe.setServings(servings);
                AbstractRecipeDisplay display = new ConsoleDisplayRecipe(recipe);
                display.displayRecipe();
            }
        } catch (IOException e) {
            System.err.println("Error reading file " + filename + ": " + e.getMessage());
        }
    }

    // Διαχείριση λίστας αγορών από πολλαπλές συνταγές
    private static void handleShoppingList(String[] recipeFiles, int servings) {
        List<Recipe> recipes = new ArrayList<>();
        boolean hasValidRecipes = false;

        for (String filename : recipeFiles) {
            try {
                if (!new File(filename).exists()) {
                    System.err.println("Warning: Recipe file '" + filename + "' not found, skipping...");
                    continue;
                }

                Recipe recipe = RecipeParser.parseRecipeFile(new File(filename));
                if (recipe != null) {
                    recipe.setServings(servings);
                    recipes.add(recipe);
                    hasValidRecipes = true;
                }
            } catch (IOException e) {
                System.err.println("Error reading file " + filename + ": " + e.getMessage());
            }
        }

        if (hasValidRecipes) {
            ShoppingList shoppingList = new ShoppingList(recipes);
            AbstractShoppingListDisplay display = new ConsoleDisplayShoppingList(shoppingList);
            display.displayShoppingList();
        } else {
            System.err.println("No valid recipes found to create shopping list");
        }
    }


    private static void displayUsage() {
        System.out.println("Recipe Manager Usage Instructions:");
        System.out.println("--------------------------------");
        System.out.println("1. To display a single recipe:");
        System.out.println("   java -jar recipes.jar [-servings] <recipe-file>");
        System.out.println("   Example: java -jar recipes.jar -2 pancakes.cook");
        System.out.println("\n2. To create a shopping list from multiple recipes:");
        System.out.println("   java -jar recipes.jar -list [-servings] <recipe-file1> [<recipe-file2> ...]");
        System.out.println("   Example: java -jar recipes.jar -list -2 pancakes.cook moussaka.cook");
    }
}