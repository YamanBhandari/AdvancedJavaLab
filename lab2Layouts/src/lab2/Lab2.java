package lab2;

import javax.swing.*;
import java.awt.*;

public class Lab2 {
    public static void main(String[] args) {
 JFrame frame = new JFrame("BorderLayout");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set BorderLayout as the layout manager
        frame.setLayout(new BorderLayout(10, 10)); // 10px horizontal and vertical gaps

        // Add buttons to each region
        frame.add(new JButton("North"), BorderLayout.NORTH);
        frame.add(new JButton("South"), BorderLayout.SOUTH);
        frame.add(new JButton("East"), BorderLayout.EAST);
        frame.add(new JButton("West"), BorderLayout.WEST);
        frame.add(new JButton("Center"), BorderLayout.CENTER);



        frame.setVisible(true);
}
}