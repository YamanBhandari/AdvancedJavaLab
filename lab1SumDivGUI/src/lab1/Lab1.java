package lab1;
import javax.swing.*;
import java.awt.event.*;

public class Lab1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Add and Divide");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // No layout manager (absolute positioning)

        // Components
        JLabel num1Label = new JLabel("Number 1:");
        num1Label.setBounds(30, 30, 80, 25);
        JTextField num1Field = new JTextField();
        num1Field.setBounds(120, 30, 150, 25);

        JLabel num2Label = new JLabel("Number 2:");
        num2Label.setBounds(30, 70, 80, 25);
        JTextField num2Field = new JTextField();
        num2Field.setBounds(120, 70, 150, 25);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(30, 110, 250, 25);

        JButton addButton = new JButton("Add");
        addButton.setBounds(60, 150, 100, 30);

        JButton divideButton = new JButton("Divide");
        divideButton.setBounds(180, 150, 100, 30);

        // Add components to frame
        frame.add(num1Label);
        frame.add(num1Field);
        frame.add(num2Label);
        frame.add(num2Field);
        frame.add(resultLabel);
        frame.add(addButton);
        frame.add(divideButton);

        // Add button logic
        addButton.addActionListener(e -> {
            try {
                int a = Integer.parseInt(num1Field.getText());
                int b = Integer.parseInt(num2Field.getText());
                resultLabel.setText("Result: " + (a + b));
            } catch (NumberFormatException ex) {
                resultLabel.setText("Result: Invalid input");
            }
        });

        divideButton.addActionListener(e -> {
            try {
                double a = Double.parseDouble(num1Field.getText());
                double b = Double.parseDouble(num2Field.getText());
                if (b == 0) {
                    resultLabel.setText("Result: Cannot divide by zero");
                } else {
                    resultLabel.setText("Result: " + (a / b));
                }
            } catch (NumberFormatException ex) {
                resultLabel.setText("Result: Invalid input");
            }
        });

        frame.setLocationRelativeTo(null); // Center the window
        frame.setVisible(true);
    }
}
