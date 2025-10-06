package org.oop2assignment;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ShoppingListDialog extends JDialog {
    private final List<Recipe> recipes;
    private final JList<String> recipeList;
    private final DefaultListModel<String> listModel;
    private final JTextArea shoppingListArea;
    private final JSpinner servingsSpinner;
    private ShoppingList shoppingList;
    private WindowShoppingListDisplay listDisplay;

    private static final int DIALOG_WIDTH = 600;
    private static final int DIALOG_HEIGHT = 500;

    public ShoppingListDialog(Frame parent, Recipe initialRecipe) {
        super(parent, "Shopping List", true);

        // Initialize recipe list with initial recipe's servings
        this.recipes = new ArrayList<>();
        this.recipes.add(initialRecipe);

        // Create list model and add initial recipe
        this.listModel = new DefaultListModel<>();
        this.listModel.addElement(initialRecipe.getName());

        // Initialize components with current servings
        this.recipeList = new JList<>(listModel);
        this.shoppingListArea = new JTextArea();
        this.servingsSpinner = new JSpinner(new SpinnerNumberModel(initialRecipe.getServings(), 1, 100, 1));

        initializeComponents();
        layoutComponents();
        setupEventHandlers();
        updateShoppingList();

        setSize(DIALOG_WIDTH, DIALOG_HEIGHT);
        setLocationRelativeTo(parent);
    }

    private void initializeComponents() {
        recipeList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        recipeList.setBorder(BorderFactory.createTitledBorder("Selected Recipes"));

        shoppingListArea.setEditable(false);
        shoppingListArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        shoppingListArea.setWrapStyleWord(true);
        shoppingListArea.setLineWrap(true);
    }

    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));

        // Create control panel (top)
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.add(new JLabel("Servings:"));
        controlPanel.add(servingsSpinner);

        // Create button panel (right)
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        JButton addRecipeButton = new JButton("Add Recipe");
        JButton removeRecipeButton = new JButton("Remove Selected");
        JButton closeButton = new JButton("Close");

        buttonPanel.add(addRecipeButton);
        buttonPanel.add(removeRecipeButton);
        buttonPanel.add(closeButton);

        // Create split pane for recipe list and buttons
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(new JScrollPane(recipeList), BorderLayout.CENTER);
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add components to dialog
        add(controlPanel, BorderLayout.NORTH);
        add(new JScrollPane(shoppingListArea), BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        // Set borders
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void setupEventHandlers() {
        // Servings spinner handler
        servingsSpinner.addChangeListener(e -> {
            int servings = (Integer) servingsSpinner.getValue();
            // Update servings for all recipes in the list
            for (Recipe recipe : recipes) {
                recipe.setServings(servings);
            }
            updateShoppingList();
        });

        // Add recipe button handler
        JButton addButton = (JButton) findComponentByText(this, "Add Recipe");
        if (addButton != null) {
            addButton.addActionListener(e -> {
                Recipe recipe = showRecipeChooser();
                if (recipe != null) {
                    // Set the same servings as current value
                    recipe.setServings((Integer) servingsSpinner.getValue());
                    recipes.add(recipe);
                    listModel.addElement(recipe.getName());
                    updateShoppingList();
                }
            });
        }

        // Remove recipe button handler
        JButton removeButton = (JButton) findComponentByText(this, "Remove Selected");
        if (removeButton != null) {
            removeButton.addActionListener(e -> {
                int[] selectedIndices = recipeList.getSelectedIndices();
                for (int i = selectedIndices.length - 1; i >= 0; i--) {
                    recipes.remove(selectedIndices[i]);
                    listModel.remove(selectedIndices[i]);
                }
                updateShoppingList();
            });
        }

        // Close button handler
        JButton closeButton = (JButton) findComponentByText(this, "Close");
        if (closeButton != null) {
            closeButton.addActionListener(e -> dispose());
        }
    }

    private void updateShoppingList() {
        shoppingList = new ShoppingList(recipes);
        listDisplay = new WindowShoppingListDisplay(shoppingList, shoppingListArea);
        listDisplay.displayShoppingList();
    }
    private Recipe showRecipeChooser() {
        // This is a placeholder - you'll need to implement actual recipe selection
        // Could be a file chooser or a list of available recipes
        JFileChooser fileChooser = new JFileChooser("recipes");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            public boolean accept(java.io.File file) {
                return file.getName().toLowerCase().endsWith(".cook") || file.isDirectory();
            }
            public String getDescription() {
                return "Recipe Files (*.cook)";
            }
        });

        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                return RecipeParser.parseRecipeFile(fileChooser.getSelectedFile());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Error loading recipe: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
        return null;
    }

    private Component findComponentByText(Container container, String text) {
        for (Component component : container.getComponents()) {
            if (component instanceof JButton && ((JButton) component).getText().equals(text)) {
                return component;
            } else if (component instanceof Container) {
                Component found = findComponentByText((Container) component, text);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }
}