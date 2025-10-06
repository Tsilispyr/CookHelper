package org.oop2assignment;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RecipeManagerGui extends JFrame {
    private JComboBox<String> recipeComboBox;
    private JButton viewRecipeButton;
    private JButton shoppingListButton;
    private JButton executeRecipeButton;
    private JPanel mainPanel;
    private List<Recipe> recipes;
    private JSpinner servingsSpinner;

    public RecipeManagerGui() {
        setTitle("Recipe Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        layoutComponents();
        setupEventHandlers();
        loadRecipesFolder();
        setContentPane(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        recipes = new ArrayList<>();
        recipeComboBox = new JComboBox<>();
        viewRecipeButton = new JButton("View Recipe");
        shoppingListButton = new JButton("Shopping List");
        executeRecipeButton = new JButton("Execute Recipe");

        // Δημιουργία spinner με ελάχιστη τιμή 1 και μέγιστη 100 μερίδες
        SpinnerNumberModel spinnerModel = new SpinnerNumberModel(1, 1, 100, 1);
        servingsSpinner = new JSpinner(spinnerModel);
        servingsSpinner.setPreferredSize(new Dimension(60, servingsSpinner.getPreferredSize().height));

        mainPanel = new JPanel(new BorderLayout(10, 10));
    }

    private void layoutComponents() {
        // Δημιουργία πάνελ επιλογής με combo box συνταγών και spinner μερίδων
        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        selectionPanel.add(new JLabel("Recipes:"));
        selectionPanel.add(recipeComboBox);
        selectionPanel.add(Box.createHorizontalStrut(20));
        selectionPanel.add(new JLabel("Servings:"));
        selectionPanel.add(servingsSpinner);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.add(viewRecipeButton);
        buttonPanel.add(shoppingListButton);
        buttonPanel.add(executeRecipeButton);

        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(selectionPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setupEventHandlers() {
        // Χειρισμός αλλαγών στο spinner μερίδων και ενημέρωση της επιλεγμένης συνταγής
        servingsSpinner.addChangeListener(e -> {
            int selectedIndex = recipeComboBox.getSelectedIndex();
            if (selectedIndex >= 0) {
                int servings = (Integer) servingsSpinner.getValue();
                recipes.get(selectedIndex).setServings(servings);
            }
        });

        // Ενημέρωση καταστάσεων κουμπιών με βάση την επιλογή συνταγής
        recipeComboBox.addActionListener(e -> {
            int selectedIndex = recipeComboBox.getSelectedIndex();
            boolean hasSelection = selectedIndex >= 0;
            viewRecipeButton.setEnabled(hasSelection);
            shoppingListButton.setEnabled(hasSelection);
            executeRecipeButton.setEnabled(hasSelection);

            if (hasSelection) {
                Recipe selectedRecipe = recipes.get(selectedIndex);
                servingsSpinner.setValue(selectedRecipe.getServings());
            }
        });

        viewRecipeButton.addActionListener(e -> {
            try {
                showRecipeView();
            } catch (Exception ex) {
                showError("Error displaying recipe", ex);
            }
        });

        shoppingListButton.addActionListener(e -> {
            try {
                showShoppingList();
            } catch (Exception ex) {
                showError("Error creating shopping list", ex);
            }
        });

        executeRecipeButton.addActionListener(e -> {
            try {
                executeRecipe();
            } catch (Exception ex) {
                showError("Error executing recipe", ex);
            }
        });
    }

    // Χρήση Factory Pattern για τη δημιουργία dialog με κοινή διεπαφή
    private interface DialogCreator{
        JDialog createDialog(Recipe recipe);
    }

    // Κλάσεις factory για κάθε τύπο dialog
    private class RecipeViewDialogCreator implements DialogCreator {
        public JDialog createDialog(Recipe recipe) {
            return new RecipeViewDialog(RecipeManagerGui.this,recipe);
        }
    }

    private class ShoppingListDialogCreator implements DialogCreator {
        public JDialog createDialog(Recipe recipe) {
            return new ShoppingListDialog(RecipeManagerGui.this,recipe);
        }
    }

    private class RecipeExecCreator implements DialogCreator {
        public JDialog createDialog(Recipe recipe) {
            return new RecipeExecDialog(RecipeManagerGui.this,recipe);
        }
    }

    // Κοινή μέθοδος εμφάνισης dialog που χρησιμοποιεί το factory pattern
    private void showDialog(DialogCreator creator) {
        int selectedIndex = recipeComboBox.getSelectedIndex();
        if (selectedIndex >= 0) {
            Recipe recipe = recipes.get(selectedIndex);
            JDialog dialog = creator.createDialog(recipe);
            dialog.setVisible(true);
        }
    }

    private void showRecipeView() {
        DialogCreator creator = new RecipeViewDialogCreator();
        showDialog(creator);
    }

    private void showShoppingList() {
        DialogCreator creator = new ShoppingListDialogCreator();
        showDialog(creator);
    }

    private void executeRecipe() {
        DialogCreator creator = new RecipeExecCreator();
        showDialog(creator);
    }

    private void showError(String message, Exception ex) {
        JOptionPane.showMessageDialog(
                this,
                message + ": " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    // Φόρτωση συνταγών από τον φάκελο recipes με έλεγχο επέκτασης .cook
    private void loadRecipesFolder() {
        File recipesFolder = new File("recipes");

        File[] recipeFiles = null;
        if (recipesFolder.exists() && recipesFolder.isDirectory()) {
            recipeFiles = recipesFolder.listFiles((dir, name) -> name.toLowerCase().endsWith(".cook"));
        }
        if (recipeFiles != null) {
            for (File file : recipeFiles) {
                try {
                    Recipe recipe = parseRecipeFile(file);
                    recipes.add(recipe);
                    recipeComboBox.addItem(recipe.getName());
                } catch (Exception e) {
                    System.err.println("Error loading recipe: " + file.getName());
                    e.printStackTrace();
                }
            }
        }
    }

    private Recipe parseRecipeFile(File file) throws IOException {
        return RecipeParser.parseRecipeFile(file);
    }
}