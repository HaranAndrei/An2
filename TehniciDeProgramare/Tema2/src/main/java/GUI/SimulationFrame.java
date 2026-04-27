package GUI;

import BusinessLogic.SelectionPolicy;
import BusinessLogic.SimulationManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimulationFrame extends JFrame {
    private JTextField clientsField = new JTextField("4", 5);
    private JTextField queuesField = new JTextField("2", 5);
    private JTextField timeLimitField = new JTextField("60", 5);
    private JTextField minArrField = new JTextField("2", 5);
    private JTextField maxArrField = new JTextField("30", 5);
    private JTextField minServField = new JTextField("2", 5);
    private JTextField maxServField = new JTextField("4", 5);

    private JComboBox<SelectionPolicy> strategyBox = new JComboBox<>(SelectionPolicy.values());

    private JButton startButton = new JButton("Start Simulation");
    public JTextArea logArea = new JTextArea(25, 50);

    public SimulationFrame() {
        setTitle("Queues Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Clients (N):")); inputPanel.add(clientsField);
        inputPanel.add(new JLabel("Queues (Q):")); inputPanel.add(queuesField);

        inputPanel.add(new JLabel("Sim Time:")); inputPanel.add(timeLimitField);
        inputPanel.add(new JLabel("Strategy:")); inputPanel.add(strategyBox);

        inputPanel.add(new JLabel("Min Arrival:")); inputPanel.add(minArrField);
        inputPanel.add(new JLabel("Max Arrival:")); inputPanel.add(maxArrField);

        inputPanel.add(new JLabel("Min Service:")); inputPanel.add(minServField);
        inputPanel.add(new JLabel("Max Service:")); inputPanel.add(maxServField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);

        logArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(logArea);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int n = Integer.parseInt(clientsField.getText());
                    int q = Integer.parseInt(queuesField.getText());
                    int time = Integer.parseInt(timeLimitField.getText());
                    int minArr = Integer.parseInt(minArrField.getText());
                    int maxArr = Integer.parseInt(maxArrField.getText());
                    int minServ = Integer.parseInt(minServField.getText());
                    int maxServ = Integer.parseInt(maxServField.getText());

                    SelectionPolicy policy = (SelectionPolicy) strategyBox.getSelectedItem();

                    logArea.setText("Simulation Started...\n\n");
                    startButton.setEnabled(false);

                    SimulationManager manager = new SimulationManager(time, maxServ, minServ, minArr, maxArr, q, n, policy, logArea);
                    Thread t = new Thread(manager);
                    t.start();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}