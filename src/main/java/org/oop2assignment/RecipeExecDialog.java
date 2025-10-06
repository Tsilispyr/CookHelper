package org.oop2assignment;

import gr.hua.dit.oop2.countdown.Countdown;
import gr.hua.dit.oop2.countdown.CountdownFactory;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class RecipeExecDialog extends JDialog implements gr.hua.dit.oop2.countdown.Notifier {
    private final Recipe recipe;
    private WindowExecDisplay execDisplay;
    private JTextArea displayArea;
    private JButton nextButton;
    private JButton previousButton;
    private JLabel timerLabel;
    private JButton startTimerButton;
    private Countdown currentTimer;
    private static final int DIALOG_WIDTH = 900;
    private static final int DIALOG_HEIGHT = 500;

    public RecipeExecDialog(Frame parent, Recipe recipe) {
        super(parent, "Recipe Execution - " + recipe.getName(), true);
        this.recipe = recipe;
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
        setupDialog();
    }

    // Αρχικοποίηση όλων των στοιχείων του παραθύρου και ρύθμιση αρχικών καταστάσεων
    private void initializeComponents() {
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        displayArea.setWrapStyleWord(true);
        displayArea.setLineWrap(true);

        execDisplay = new WindowExecDisplay(recipe, displayArea);

        nextButton = new JButton("Next Step ▶");
        previousButton = new JButton("◀ Previous");
        startTimerButton = new JButton("Start Timer");
        timerLabel = new JLabel("No timer active", SwingConstants.CENTER);

        previousButton.setEnabled(false);
        startTimerButton.setEnabled(false);

        execDisplay.displayStep();
        updateTimerAvailability();
    }

    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));


        JPanel navigationPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        navigationPanel.add(previousButton);
        navigationPanel.add(nextButton);


        JPanel timerPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        timerPanel.add(timerLabel);
        timerPanel.add(startTimerButton);


        add(navigationPanel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(timerPanel, BorderLayout.SOUTH);


        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    private void setupEventHandlers() {

        nextButton.addActionListener(e -> {
            if (execDisplay.hasNextStep()) {
                stopTimer(); // Stop current timer before moving to next step
                execDisplay.nextStep();
                execDisplay.displayStep();
                previousButton.setEnabled(true);
                nextButton.setEnabled(execDisplay.hasNextStep());
                updateTimerAvailability();
            }
        });


        previousButton.addActionListener(e -> {
            if (execDisplay.hasPreviousStep()) {
                stopTimer(); // Stop current timer before moving to previous step
                execDisplay.previousStep();
                execDisplay.displayStep();
                nextButton.setEnabled(true);
                previousButton.setEnabled(execDisplay.hasPreviousStep());
                updateTimerAvailability();
            }
        });


        startTimerButton.addActionListener(e -> {
            RecipeStep currentStep = recipe.getRecipeSteps().get(execDisplay.currentStep);
            int time = currentStep.getTotalStepTime();
            if (time > 0) {
                startTimer(time);
            }
        });


        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                stopTimer();
            }
        });
    }

    private void setupDialog() {
        setSize(DIALOG_WIDTH, DIALOG_HEIGHT);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void updateTimerAvailability() {
        RecipeStep currentStep = recipe.getRecipeSteps().get(execDisplay.currentStep);
        boolean hasTimer = currentStep.getTotalStepTime() > 0;
        startTimerButton.setEnabled(hasTimer && currentTimer == null);

        if (!hasTimer) {
            timerLabel.setText("No timer for this step");
        } else if (currentTimer == null) {
            timerLabel.setText("Timer available: " + currentStep.getTotalStepTime() + " minutes");
        }

    }

    // Διαχείριση του χρονομέτρου με ξεχωριστό thread για την ενημέρωση του UI
    private void startTimer(int minutes) {
        stopTimer();
        currentTimer = CountdownFactory.countdown(minutes * 60);
        currentTimer.addNotifier(this);
        currentTimer.start();
        startTimerButton.setEnabled(false);

        // Ξεχωριστό thread για την ενημέρωση του UI χωρίς να μπλοκάρει το κύριο thread
        new Thread(() -> {
            while (currentTimer != null && currentTimer.secondsRemaining() > 0) {
                SwingUtilities.invokeLater(() ->
                        timerLabel.setText(formatRemainingTime(currentTimer.secondsRemaining()))
                );
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }).start();
    }

    // Ασφαλής διακοπή του χρονομέτρου και επαναφορά του UI
    private void stopTimer() {
        if (currentTimer != null) {
            currentTimer.stop();
            currentTimer = null;
            startTimerButton.setEnabled(true);
            updateTimerAvailability();
        }
    }

    private String formatRemainingTime(long seconds) {
        long minutes = seconds / 60;
        long remainingSeconds = seconds % 60;
        return String.format("Time remaining: %02d:%02d", minutes, remainingSeconds);
    }

    // Ενημέρωση όταν ολοκληρωθεί το χρονόμετρο
    @Override
    public void finished(Countdown c) {
        SwingUtilities.invokeLater(() -> {
            timerLabel.setText("Timer finished!");
            JOptionPane.showMessageDialog(this,
                    "Timer for current step has finished!",
                    "Timer Complete",
                    JOptionPane.INFORMATION_MESSAGE);
            currentTimer = null;
            updateTimerAvailability();
        });
    }
}