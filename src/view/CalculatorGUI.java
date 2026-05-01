package view;

import model.CalculatorModel;

import javax.swing.*;
import java.awt.*;

public class CalculatorGUI {

    private JFrame frame;
    private JTextField display;
    private final CalculatorModel model;

    private double firstOperand = 0;
    private String currentOperator = "";
    private boolean isNewInput = true;

    public CalculatorGUI() {
        this.model = new CalculatorModel();
        initializeUI();
    }

    private void initializeUI() {
        frame = new JFrame("Calculadora Java");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null);

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 36));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        frame.add(display, BorderLayout.NORTH);

        JPanel buttonPanel = getJPanel();
        frame.add(buttonPanel, BorderLayout.CENTER);
    }

    private JPanel getJPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "C", "0", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 24));
            button.setFocusPainted(false);

            button.addActionListener(_ -> handleButtonClick(text));

            buttonPanel.add(button);
        }

        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return buttonPanel;
    }

    private void handleButtonClick(String value) {
        if (value.matches("[0-9]")) {
            handleNumber(value);
        } else if (value.equals("C")) {
            clearDisplay();
        } else if (value.equals("=")) {
            calculateResult();
        } else {
            handleOperator(value);
        }
    }

    private void handleNumber(String num) {
        if (isNewInput) {
            display.setText(num);
            isNewInput = false;
        } else {
            display.setText(display.getText() + num);
        }
    }

    private void handleOperator(String operator) {
        try {
            firstOperand = Double.parseDouble(display.getText());
            currentOperator = operator;
            isNewInput = true;
        } catch (NumberFormatException ex) {
            display.setText("Erro");
            isNewInput = true;
        }
    }

    private void calculateResult() {
        if (currentOperator.isEmpty()) return;

        try {
            double secondOperand = Double.parseDouble(display.getText());
            double result = model.calculate(firstOperand, secondOperand, currentOperator);

            if (result == (long) result) {
                display.setText(String.format("%d", (long) result));
            } else {
                display.setText(String.valueOf(result));
            }

            currentOperator = "";
            isNewInput = true;
        } catch (ArithmeticException ex) {
            display.setText("Erro: /0");
            isNewInput = true;
        } catch (Exception ex) {
            display.setText("Erro");
            isNewInput = true;
        }
    }

    private void clearDisplay() {
        display.setText("0");
        firstOperand = 0;
        currentOperator = "";
        isNewInput = true;
    }

    public void show() {
        frame.setVisible(true);
    }
}
