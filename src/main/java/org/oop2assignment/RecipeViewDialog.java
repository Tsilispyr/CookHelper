package org.oop2assignment;

import javax.swing.*;
import java.awt.*;

public class RecipeViewDialog extends JDialog {
    private final Recipe recipe;
    private JSpinner servingsSpinner;
    private JTextArea recipeDetailsArea;
    private JPanel mainPanel;
    private WindowRecipeDisplay recipeDisplay;
    private static final int DIALOG_WIDTH = 800;
    private static final int DIALOG_HEIGHT = 750;

    public RecipeViewDialog(Frame parent, Recipe recipe) {
        super(parent, "Recipe Details", true);
        this.recipe = recipe;
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
        setupDialog();
    }

    private void initializeComponents() {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create servings control panel
        JPanel servingsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        servingsPanel.add(new JLabel("Servings:"));
        SpinnerNumberModel spinnerModel = new SpinnerNumberModel(recipe.getServings(), 1, 100, 1);
        servingsSpinner = new JSpinner(spinnerModel);
        servingsPanel.add(servingsSpinner);

        // Initialize recipe details area
        recipeDetailsArea = new JTextArea();
        recipeDetailsArea.setEditable(false);
        recipeDetailsArea.setWrapStyleWord(true);
        recipeDetailsArea.setLineWrap(true);
        recipeDetailsArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        // Initialize recipe display
        recipeDisplay = new WindowRecipeDisplay(recipe, recipeDetailsArea);

        // Add components to main panel
        mainPanel.add(servingsPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(recipeDetailsArea), BorderLayout.CENTER);
    }

    private void layoutComponents() {
        // Update recipe display
        recipeDisplay.displayRecipe();
    }

    private void setupEventHandlers() {
        // Add change listener to servings spinner
        servingsSpinner.addChangeListener(e -> {
            int newServings = (Integer) servingsSpinner.getValue();
            recipe.setServings(newServings);
            recipeDisplay.displayRecipe();
        });

        // Add close button
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(closeButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setupDialog() {
        setContentPane(mainPanel);
        setSize(DIALOG_WIDTH, DIALOG_HEIGHT);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }


}