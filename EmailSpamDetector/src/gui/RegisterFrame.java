package gui;

import database.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterFrame extends JFrame {

    JTextField usernameField;

    JPasswordField passwordField;

    public RegisterFrame() {

        // Window title
        setTitle("Register User");

        // Window size
        setSize(400, 300);

        // Close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Open at center
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(7, 1, 10, 10));

        // Title
        JLabel title = new JLabel(
                "REGISTER USER",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 20));

        // Input fields
        usernameField = new JTextField();

        passwordField = new JPasswordField();

        // Buttons
        JButton registerBtn = new JButton("Register");

        JButton backBtn = new JButton("Back");

        // Add components
        panel.add(title);

        panel.add(new JLabel("Username"));

        panel.add(usernameField);

        panel.add(new JLabel("Password"));

        panel.add(passwordField);

        panel.add(registerBtn);

        panel.add(backBtn);

        // Add panel
        add(panel);

        // Register button action
        registerBtn.addActionListener(e -> registerUser());

        // Back button action
        backBtn.addActionListener(e -> {

            dispose();

            new LoginFrame();
        });

        setVisible(true);
    }

    // Register method
    private void registerUser() {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1,
                    usernameField.getText());

            ps.setString(2,
                    new String(passwordField.getPassword()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Registration Successful!"
            );

            ps.close();

            conn.close();

            dispose();

            new LoginFrame();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "User already exists!"
            );
        }
    }
}