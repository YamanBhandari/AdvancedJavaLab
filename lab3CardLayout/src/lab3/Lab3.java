/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab3;

/**
 *
 * @author LENOVO
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab3 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Tabbed Pane");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Tab 1: Circle and Line
        JPanel drawPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.RED);
                g.drawOval(50, 50, 100, 100); // Draws a Circle
                g.setColor(Color.BLUE);
                g.drawLine(30, 30, 150, 150); // Draws a Line
            }
        };
        tabbedPane.addTab("Circle & Line", drawPanel);

        // Tab 2: Rectangle with "Hello BCA"
        JPanel textPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.GREEN);
                g.fillRect(50, 50, 200, 100); // Draws a Rectangle

                g.setColor(Color.WHITE);
                g.setFont(new Font("Serif", Font.BOLD, 20));
                g.drawString("Hello There!!", 80, 110); // Draws Text inside Rectangle
            }
        };
        tabbedPane.addTab("Hello", textPanel);

        // Tab 3: CardLayout
        JPanel cardPanel = new JPanel();
        CardLayout cardLayout = new CardLayout();
        cardPanel.setLayout(cardLayout);

        JPanel card1 = new JPanel();
        card1.setBackground(Color.CYAN);
        card1.add(new JLabel("Card 1"));

        JPanel card2 = new JPanel();
        card2.setBackground(Color.ORANGE);
        card2.add(new JLabel("Card 2"));

        cardPanel.add(card1, "Card 1");
        cardPanel.add(card2, "Card 2");

        // Buttons to switch cards
        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(e -> cardLayout.next(cardPanel));

        JPanel cardControlPanel = new JPanel();
        cardControlPanel.add(nextButton);

        JPanel finalCardPanel = new JPanel(new BorderLayout());
        finalCardPanel.add(cardPanel, BorderLayout.CENTER);
        finalCardPanel.add(cardControlPanel, BorderLayout.SOUTH);

        tabbedPane.addTab("Card Layout", finalCardPanel);

        frame.add(tabbedPane);
        frame.setVisible(true);
    }
}