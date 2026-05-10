import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel stepPanel;

    private int currentStep = 1;

    private ScenarioRepository repository;
    private Scenario selectedScenario;

    private JTextField usernameField;
    private JTextField schoolField;
    private JTextField sessionField;

    private JRadioButton productQualityButton;
    private JRadioButton processQualityButton;

    private JRadioButton educationButton;
    private JRadioButton healthButton;

    private JComboBox<Scenario> scenarioBox;

    private JTable planTable;
    private JTable collectTable;
    private JPanel analysisPanel;

    public MainFrame() {
        repository = new ScenarioRepository();

        setTitle("ISO 15939 Measurement Process Simulator");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        stepPanel = new JPanel(new GridLayout(1, 5));
        add(stepPanel, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createProfilePanel(), "1");
        mainPanel.add(createDefinePanel(), "2");
        mainPanel.add(createPlanPanel(), "3");
        mainPanel.add(createCollectPanel(), "4");
        mainPanel.add(createAnalysePanel(), "5");

        add(mainPanel, BorderLayout.CENTER);

        updateStepIndicator();
    }

    private void updateStepIndicator() {
        stepPanel.removeAll();

        String[] steps = {"Profile", "Define", "Plan", "Collect", "Analyse"};

        for (int i = 0; i < steps.length; i++) {
            JLabel label = new JLabel("", SwingConstants.CENTER);

            if (i + 1 < currentStep) {
                label.setText("✓ " + steps[i]);
            } else {
                label.setText((i + 1) + ". " + steps[i]);
            }

            if (i + 1 == currentStep) {
                label.setFont(new Font("Arial", Font.BOLD, 16));
                label.setForeground(Color.BLUE);
            } else {
                label.setFont(new Font("Arial", Font.PLAIN, 14));
                label.setForeground(Color.DARK_GRAY);
            }

            stepPanel.add(label);
        }

        stepPanel.revalidate();
        stepPanel.repaint();
    }

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Step 1: Profile", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(80, 180, 80, 180));

        usernameField = new JTextField();
        schoolField = new JTextField();
        sessionField = new JTextField();

        formPanel.add(new JLabel("Username:"));
        formPanel.add(usernameField);

        formPanel.add(new JLabel("School:"));
        formPanel.add(schoolField);

        formPanel.add(new JLabel("Session Name:"));
        formPanel.add(sessionField);

        panel.add(formPanel, BorderLayout.CENTER);

        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(e -> {
            if (usernameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your username to continue.");
            } else if (schoolField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your school name to continue.");
            } else if (sessionField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a session name to continue.");
            } else {
                goToStep(2);
            }
        });

        panel.add(nextButton, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createDefinePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Step 2: Define Quality Dimensions", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(50, 150, 50, 150));

        JPanel qualityPanel = new JPanel(new FlowLayout());
        qualityPanel.setBorder(BorderFactory.createTitledBorder("Quality Type"));

        productQualityButton = new JRadioButton("Product Quality", true);
        processQualityButton = new JRadioButton("Process Quality");

        ButtonGroup qualityGroup = new ButtonGroup();
        qualityGroup.add(productQualityButton);
        qualityGroup.add(processQualityButton);

        qualityPanel.add(productQualityButton);
        qualityPanel.add(processQualityButton);

        JPanel modePanel = new JPanel(new FlowLayout());
        modePanel.setBorder(BorderFactory.createTitledBorder("Mode"));

        educationButton = new JRadioButton("Education", true);
        healthButton = new JRadioButton("Health");

        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(educationButton);
        modeGroup.add(healthButton);

        modePanel.add(educationButton);
        modePanel.add(healthButton);

        JPanel scenarioPanel = new JPanel(new FlowLayout());
        scenarioPanel.setBorder(BorderFactory.createTitledBorder("Scenario"));

        scenarioBox = new JComboBox<>();
        scenarioPanel.add(scenarioBox);

        educationButton.addActionListener(e -> loadScenarios());
        healthButton.addActionListener(e -> loadScenarios());

        formPanel.add(qualityPanel);
        formPanel.add(modePanel);
        formPanel.add(scenarioPanel);

        panel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton backButton = new JButton("Back");
        JButton nextButton = new JButton("Next");

        backButton.addActionListener(e -> goToStep(1));

        nextButton.addActionListener(e -> {
            selectedScenario = (Scenario) scenarioBox.getSelectedItem();

            if (selectedScenario == null) {
                JOptionPane.showMessageDialog(this, "Please select a scenario to continue.");
            } else {
                loadPlanTable();
                goToStep(3);
            }
        });

        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        SwingUtilities.invokeLater(this::loadScenarios);

        return panel;
    }

    private void loadScenarios() {
        scenarioBox.removeAllItems();

        String selectedMode;

        if (educationButton.isSelected()) {
            selectedMode = "Education";
        } else {
            selectedMode = "Health";
        }

        ArrayList<Scenario> scenarios = repository.getScenariosByMode(selectedMode);

        for (Scenario scenario : scenarios) {
            scenarioBox.addItem(scenario);
        }
    }

    private JPanel createPlanPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Step 3: Plan Measurement", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        planTable = new JTable();
        panel.add(new JScrollPane(planTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton backButton = new JButton("Back");
        JButton nextButton = new JButton("Next");

        backButton.addActionListener(e -> goToStep(2));

        nextButton.addActionListener(e -> {
            loadCollectTable();
            goToStep(4);
        });

        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void loadPlanTable() {
        String[] columns = {
                "Dimension",
                "Dimension Coeff",
                "Metric",
                "Metric Coeff",
                "Direction",
                "Range",
                "Unit"
        };

        ArrayList<Object[]> rows = new ArrayList<>();

        for (Dimension dimension : selectedScenario.getDimensions()) {
            for (Metric metric : dimension.getMetrics()) {
                rows.add(new Object[]{
                        dimension.getName(),
                        dimension.getCoefficient(),
                        metric.getName(),
                        metric.getCoefficient(),
                        metric.getDirection(),
                        metric.getMinValue() + " - " + metric.getMaxValue(),
                        metric.getUnit()
                });
            }
        }

        DefaultTableModel model = new DefaultTableModel(rows.toArray(new Object[0][]), columns);
        planTable.setModel(model);
    }

    private JPanel createCollectPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Step 4: Collect Data", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        collectTable = new JTable();
        panel.add(new JScrollPane(collectTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton backButton = new JButton("Back");
        JButton nextButton = new JButton("Next");

        backButton.addActionListener(e -> goToStep(3));

        nextButton.addActionListener(e -> {
            loadAnalysisPanel();
            goToStep(5);
        });

        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void loadCollectTable() {
        String[] columns = {
                "Metric",
                "Direction",
                "Range",
                "Value",
                "Score (1-5)",
                "Coeff / Unit"
        };

        ArrayList<Object[]> rows = new ArrayList<>();

        for (Dimension dimension : selectedScenario.getDimensions()) {
            for (Metric metric : dimension.getMetrics()) {
                double score = ScoreCalculator.calculateMetricScore(metric);

                rows.add(new Object[]{
                        metric.getName(),
                        metric.getDirection(),
                        metric.getMinValue() + " - " + metric.getMaxValue(),
                        metric.getValue(),
                        score,
                        metric.getCoefficient() + " / " + metric.getUnit()
                });
            }
        }

        DefaultTableModel model = new DefaultTableModel(rows.toArray(new Object[0][]), columns);
        collectTable.setModel(model);
    }

    private JPanel createAnalysePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Step 5: Analyse Results", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        analysisPanel = new JPanel();
        analysisPanel.setLayout(new BoxLayout(analysisPanel, BoxLayout.Y_AXIS));

        panel.add(new JScrollPane(analysisPanel), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton backButton = new JButton("Back");
        JButton exitButton = new JButton("Exit");

        backButton.addActionListener(e -> goToStep(4));
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(backButton);
        buttonPanel.add(exitButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void loadAnalysisPanel() {
        analysisPanel.removeAll();

        double lowestScore = Double.MAX_VALUE;
        String lowestDimension = "";

        ArrayList<Double> scores = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();

        for (Dimension dimension : selectedScenario.getDimensions()) {
            double score = ScoreCalculator.calculateDimensionScore(dimension);

            scores.add(score);
            names.add(dimension.getName());

            JPanel rowPanel = new JPanel(new BorderLayout());
            rowPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

            JLabel label = new JLabel(dimension.getName() + " Score: " + score);
            JProgressBar bar = new JProgressBar(0, 50);
            bar.setValue((int) (score * 10));
            bar.setStringPainted(true);
            bar.setString(score + " / 5.0");

            rowPanel.add(label, BorderLayout.WEST);
            rowPanel.add(bar, BorderLayout.CENTER);

            analysisPanel.add(rowPanel);

            if (score < lowestScore) {
                lowestScore = score;
                lowestDimension = dimension.getName();
            }
        }

        RadarChartPanel radar = new RadarChartPanel(names, scores);
        radar.setPreferredSize(new java.awt.Dimension(500, 300));
        radar.setBorder(BorderFactory.createTitledBorder("Radar Chart"));

        analysisPanel.add(radar);

        double gap = Math.round((5.0 - lowestScore) * 10.0) / 10.0;

        JTextArea gapArea = new JTextArea();
        gapArea.setEditable(false);
        gapArea.setFont(new Font("Arial", Font.PLAIN, 15));
        gapArea.setText(
                "Gap Analysis\n\n" +
                        "Lowest Dimension: " + lowestDimension + "\n" +
                        "Score: " + lowestScore + "\n" +
                        "Gap Value: " + gap + "\n" +
                        "Quality Level: " + ScoreCalculator.getQualityLabel(lowestScore) + "\n\n" +
                        "This dimension has the lowest score and requires the most improvement."
        );

        gapArea.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        analysisPanel.add(gapArea);

        analysisPanel.revalidate();
        analysisPanel.repaint();
    }

    private void goToStep(int step) {
        currentStep = step;
        cardLayout.show(mainPanel, String.valueOf(step));
        updateStepIndicator();
    }
}