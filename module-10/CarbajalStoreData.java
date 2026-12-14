
/*
 * Name: Natalia Carbajal
 * Date: December 13, 2026
 * Assignment: Module 10.2
 * Description: Displays and updates fan information
 * using Java and JDBC.
 */

import java.sql.*;
import javax.swing.*;
import java.awt.*;

public class CarbajalStoreData {

    // Database connection information
    private static final String URL =
            "jdbc:mysql://localhost:3306/databasedb";
    private static final String USER = "student1";
    private static final String PASSWORD = "pass";

    // Text fields for fan information
    JTextField id = new JTextField();
    JTextField firstName = new JTextField();
    JTextField lastName = new JTextField();
    JTextField favoriteTeam = new JTextField();

    // Create the application window
    public void storeData() {

        // Load the MySQL JDBC driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "MySQL Connector was not found.");
            return;
        }

        JFrame frame = new JFrame("Fan Information");
        frame.setLayout(new GridLayout(5, 2, 5, 5));

        // Add labels and text fields
        frame.add(new JLabel("Fan ID:"));
        frame.add(id);

        frame.add(new JLabel("First Name:"));
        frame.add(firstName);

        frame.add(new JLabel("Last Name:"));
        frame.add(lastName);

        frame.add(new JLabel("Favorite Team:"));
        frame.add(favoriteTeam);

        // Create the two required buttons
        JButton display = new JButton("Display");
        JButton update = new JButton("Update");

        frame.add(display);
        frame.add(update);

        // Find and display a fan by ID
        display.addActionListener(e -> {
            try (Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD)) {

                String sql = "SELECT * FROM fans WHERE ID = ?";
                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(id.getText()));

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    firstName.setText(rs.getString("firstname"));
                    lastName.setText(rs.getString("lastname"));
                    favoriteTeam.setText(rs.getString("favoriteteam"));
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Fan not found.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Error: " + ex.getMessage());
            }
        });

        // Save changes to the selected fan
        update.addActionListener(e -> {
            try (Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD)) {

                String sql = "UPDATE fans SET firstname = ?, "
                        + "lastname = ?, favoriteteam = ? WHERE ID = ?";

                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setString(1, firstName.getText());
                ps.setString(2, lastName.getText());
                ps.setString(3, favoriteTeam.getText());
                ps.setInt(4, Integer.parseInt(id.getText()));

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Fan information updated!");
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Fan not found.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Error: " + ex.getMessage());
            }
        });

        // Set up and display the window
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Start the application
    public static void main(String[] args) {
        new CarbajalStoreData().storeData();
    }
}