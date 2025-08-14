package lab5rmi;

import javax.swing.*;
import java.awt.event.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class HelloClient {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorGUI().createAndShowGUI());
    }
}

class CalculatorGUI {
    private Hello stub;

    public void createAndShowGUI() {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            stub = (Hello) registry.lookup("Hello");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error connecting to server: " + e.getMessage());
            return;
        }

        JFrame frame = new JFrame("RMI Calculator");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel lbl1 = new JLabel("Number 1:");
        lbl1.setBounds(30, 30, 100, 25);
        frame.add(lbl1);

        JTextField txt1 = new JTextField();
        txt1.setBounds(130, 30, 200, 25);
        frame.add(txt1);

        JLabel lbl2 = new JLabel("Number 2:");
        lbl2.setBounds(30, 65, 100, 25);
        frame.add(lbl2);

        JTextField txt2 = new JTextField();
        txt2.setBounds(130, 65, 200, 25);
        frame.add(txt2);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(30, 110, 80, 30);
        frame.add(btnAdd);

        JButton btnSub = new JButton("Subtract");
        btnSub.setBounds(120, 110, 100, 30);
        frame.add(btnSub);

        JButton btnMul = new JButton("Multiply");
        btnMul.setBounds(230, 110, 100, 30);
        frame.add(btnMul);

        JButton btnDiv = new JButton("Divide");
        btnDiv.setBounds(140, 150, 100, 30);
        frame.add(btnDiv);

        JLabel resultLabel = new JLabel("Result: ");
        resultLabel.setBounds(30, 190, 300, 25);
        frame.add(resultLabel);

        ActionListener listener = (ActionEvent e) -> {
            try {
                double a = Double.parseDouble(txt1.getText());
                double b = Double.parseDouble(txt2.getText());
                double result = 0;

                if (e.getSource() == btnAdd) {
                    result = stub.add(a, b);
                } else if (e.getSource() == btnSub) {
                    result = stub.subtract(a, b);
                } else if (e.getSource() == btnMul) {
                    result = stub.multiply(a, b);
                } else if (e.getSource() == btnDiv) {
                    result = stub.divide(a, b);
                }

                resultLabel.setText("Result: " + result);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid numbers.");
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Remote error: " + ex.getMessage());
            }
        };

        btnAdd.addActionListener(listener);
        btnSub.addActionListener(listener);
        btnMul.addActionListener(listener);
        btnDiv.addActionListener(listener);

        frame.setVisible(true);
    }
}
