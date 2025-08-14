package lab4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Lab4 {
    // Database connection details
    static final String URL = "jdbc:mysql://localhost:3306/contact"; // Change database name
    static final String USER = "root"; // Change to your DB username
    static final String PASSWORD = "root"; // Change to your DB password

    public static void main(String[] args) {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "MySQL JDBC Driver not found. Add the connector JAR.");
            return;
        }

        // Create frame
        JFrame frame = new JFrame("Contact");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create Menu Bar
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem insertItem = new JMenuItem("Insert");
        JMenuItem updateItem = new JMenuItem("Update");
        JMenuItem deleteItem = new JMenuItem("Delete");

        // View Menu
        JMenu viewMenu = new JMenu("View");
        JMenuItem normalViewItem = new JMenuItem("Normal View");
        JMenuItem scrollViewItem = new JMenuItem("Scroll View");

        // Add menu items to File Menu
        fileMenu.add(insertItem);
        fileMenu.add(updateItem);
        fileMenu.add(deleteItem);

        // Add menu items to View Menu
        viewMenu.add(normalViewItem);
        viewMenu.add(scrollViewItem);

        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(viewMenu);

        // Set menu bar
        frame.setJMenuBar(menuBar);

        // Action Listeners
        insertItem.addActionListener(e -> insertRecord());
        updateItem.addActionListener(e -> updateRecord());
        deleteItem.addActionListener(e -> deleteRecord());
        normalViewItem.addActionListener(e -> normalView());
        scrollViewItem.addActionListener(e -> scrollView());

        // Show frame
        frame.setVisible(true);
    }

    // Method to insert a record
    private static void insertRecord() {
        JTextField nameField = new JTextField();
        JTextField contactField = new JTextField();
        JTextField addressField = new JTextField();

        Object[] fields = {
                "Name:", nameField,
                "Contact:", contactField,
                "Address:", addressField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "Insert Record", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO students (name, contact, address) VALUES (?, ?, ?)")) {
                stmt.setString(1, nameField.getText());
                stmt.setString(2, contactField.getText());
                stmt.setString(3, addressField.getText());
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Record Inserted Successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }
    }

    // Method to update a record
    private static void updateRecord() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField contactField = new JTextField();
        JTextField addressField = new JTextField();

        Object[] fields = {
                "ID:", idField,
                "New Name:", nameField,
                "New Contact:", contactField,
                "New Address:", addressField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "Update Record", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement stmt = conn.prepareStatement("UPDATE students SET name=?, contact=?, address=? WHERE id=?")) {
                stmt.setString(1, nameField.getText());
                stmt.setString(2, contactField.getText());
                stmt.setString(3, addressField.getText());
                stmt.setInt(4, Integer.parseInt(idField.getText()));
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Record Updated Successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }
    }

    // Method to delete a record
    private static void deleteRecord() {
        String id = JOptionPane.showInputDialog("Enter ID to Delete:");
        if (id != null) {
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement stmt = conn.prepareStatement("DELETE FROM students WHERE id=?")) {
                stmt.setInt(1, Integer.parseInt(id));
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Record Deleted Successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }
    }

    // Method for Normal View
    private static void normalView() {
        String id = JOptionPane.showInputDialog("Enter ID to View:");
        if (id != null) {
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement stmt = conn.prepareStatement("SELECT * FROM students WHERE id=?")) {
                stmt.setInt(1, Integer.parseInt(id));
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "ID: " + rs.getInt("id") +
                            "\nName: " + rs.getString("name") +
                            "\nContact: " + rs.getString("contact") +
                            "\nAddress: " + rs.getString("address"));
                } else {
                    JOptionPane.showMessageDialog(null, "No Record Found!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }
    }

    // Method for Scroll View
    private static void scrollView() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
             ResultSet rs = stmt.executeQuery("SELECT id, name, contact, address FROM students")) {

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "No Records Found!");
                return;
            }

            StringBuilder data = new StringBuilder();
            do {
                data.append("ID: ").append(rs.getInt("id"))
                        .append("\nName: ").append(rs.getString("name"))
                        .append("\nContact: ").append(rs.getString("contact"))
                        .append("\nAddress: ").append(rs.getString("address"))
                        .append("\n\n");
            } while (rs.next());

            JTextArea textArea = new JTextArea(data.toString(), 10, 30);
            textArea.setEditable(false);
            JOptionPane.showMessageDialog(null, new JScrollPane(textArea), "Scrollable View", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }
}
