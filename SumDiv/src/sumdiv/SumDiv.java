
package sumdiv;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SumDiv extends JFrame {
    private JTextField numberField1, numberField2;
    private JButton sumButton, divideButton;
    private JLabel resultLabel;

    public SumDiv() {
        setTitle("Simple Calculator");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        numberField1 = new JTextField(10);
        numberField2 = new JTextField(10);

        sumButton = new JButton("Sum");
        divideButton = new JButton("Divide");

        resultLabel = new JLabel("Result will be shown here");

        // Layout setup
        setLayout(new GridLayout(6, 1));
        add(new JLabel("Enter first number:"));
        add(numberField1);
        add(new JLabel("Enter second number:"));
        add(numberField2);
        add(sumButton);
        add(divideButton);
        add(resultLabel);

        sumButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(numberField1.getText());
                    double num2 = Double.parseDouble(numberField2.getText());
                    double sum = num1 + num2;
                    resultLabel.setText("Sum: " + sum);
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Please enter valid numbers");
                }
            }
        });

        divideButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(numberField1.getText());
                    double num2 = Double.parseDouble(numberField2.getText());
                    if (num2 == 0) {
                        resultLabel.setText("Cannot divide by zero");
                    } else {
                        double div = num1 / num2;
                        resultLabel.setText("Division: " + div);
                    }
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Please enter valid numbers");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SumDiv().setVisible(true);
        });
    }
}

