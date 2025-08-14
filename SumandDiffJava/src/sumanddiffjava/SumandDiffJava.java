package sumanddiffjava;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SumandDiffJava {
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("Sum and Difference Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 200);
        frame.setLayout(new GridBagLayout());
        frame.setLocationRelativeTo(null); // center on screen

        // Create UI components
        JTextField t1 = new JTextField(10);
        JTextField t2 = new JTextField(10);
        JLabel resultLabel = new JLabel("Result will be shown here");

        // Use larger font for better visibility
        Font font = new Font("Arial", Font.PLAIN, 16);
        t1.setFont(font);
        t2.setFont(font);
        resultLabel.setFont(font);

        // Layout setup
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // padding

        gbc.gridx = 0;
        gbc.gridy = 0;
        frame.add(new JLabel("Number 1:"), gbc);

        gbc.gridx = 1;
        frame.add(t1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        frame.add(new JLabel("Number 2:"), gbc);

        gbc.gridx = 1;
        frame.add(t2, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        frame.add(resultLabel, gbc);

        // Add mouse listener to the whole frame (content pane)
        frame.getContentPane().addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                try {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());
                    resultLabel.setText("Sum: " + (a + b));
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Please enter valid numbers");
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                try {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());
                    resultLabel.setText("Difference: " + (a - b));
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Please enter valid numbers");
                }
            }
        });

        frame.setVisible(true);
    }
}
