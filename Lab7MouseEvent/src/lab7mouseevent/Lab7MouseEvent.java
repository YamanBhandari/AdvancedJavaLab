package lab7mouseevent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab7MouseEvent extends JFrame implements MouseListener, MouseMotionListener {

    JLabel actionLabel;
    JLabel positionLabel;

    public Lab7MouseEvent() {
        setTitle("Mouse Tracker Application - Lab 7");
        setSize(500, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 255, 250));

        actionLabel = new JLabel("Mouse Action: ");
        actionLabel.setBounds(50, 50, 400, 30);
        actionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(actionLabel);

        positionLabel = new JLabel("Position: ");
        positionLabel.setBounds(50, 100, 400, 30);
        positionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(positionLabel);

        addMouseListener(this);
        addMouseMotionListener(this);

        setVisible(true);
    }

    // MouseListener methods
    public void mouseClicked(MouseEvent e) {
        actionLabel.setText("Mouse Action: Clicked");
        positionLabel.setText("Position: (" + e.getX() + ", " + e.getY() + ")");
    }

    public void mousePressed(MouseEvent e) {
        actionLabel.setText("Mouse Action: Pressed");
    }

    public void mouseReleased(MouseEvent e) {
        actionLabel.setText("Mouse Action: Released");
    }

    public void mouseEntered(MouseEvent e) {
        actionLabel.setText("Mouse Action: Entered the Frame");
    }

    public void mouseExited(MouseEvent e) {
        actionLabel.setText("Mouse Action: Exited the Frame");
    }

    // MouseMotionListener methods
    public void mouseDragged(MouseEvent e) {
        actionLabel.setText("Mouse Action: Dragging...");
        positionLabel.setText("Position: (" + e.getX() + ", " + e.getY() + ")");
    }

    public void mouseMoved(MouseEvent e) {
        actionLabel.setText("Mouse Action: Moving...");
        positionLabel.setText("Position: (" + e.getX() + ", " + e.getY() + ")");
    }

    public static void main(String[] args) {
        new Lab7MouseEvent();
    }
}
