package gui;

import database.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginFrame extends JFrame {

    JTextField usernameField;

    JPasswordField passwordField;

    public LoginFrame() {

        // Frame title
        setTitle("Email Spam Detector - Login");

        // Frame size
        setSize(500, 350);

        // Close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center screen
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(new BorderLayout());

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Title
        JLabel title = new JLabel(
                "EMAIL SPAM DETECTOR",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        title.setForeground(new Color(33, 37, 41));

        mainPanel.add(title, BorderLayout.NORTH);

        // Center form panel
        JPanel formPanel = new JPanel();

        formPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username Label
        gbc.gridx = 0;
        gbc.gridy = 0;

        formPanel.add(new JLabel("Username:"), gbc);

        // Username Field
        gbc.gridx = 1;

        usernameField = new JTextField(15);

        formPanel.add(usernameField, gbc);

        // Password Label
        gbc.gridx = 0;
        gbc.gridy = 1;

        formPanel.add(new JLabel("Password:"), gbc);

        // Password Field
        gbc.gridx = 1;

        passwordField = new JPasswordField(15);

        formPanel.add(passwordField, gbc);

        // Login Button
        gbc.gridx = 0;
        gbc.gridy = 2;

        JButton loginBtn = new JButton("Login");

        formPanel.add(loginBtn, gbc);

        // Register Button
        gbc.gridx = 1;

        JButton registerBtn = new JButton("Register");

        formPanel.add(registerBtn, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Add main panel
        add(mainPanel);

        // Login button action
        loginBtn.addActionListener(e -> login());

        // Register button action
        registerBtn.addActionListener(e -> {

            dispose();

            new RegisterFrame();
        });

        setVisible(true);
    }

    // Login method
    private void login() {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1,
                    usernameField.getText());

            ps.setString(2,
                    new String(passwordField.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
        this,
        "Login Successful!"
);

dispose();

new DashboardFrame();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password"
                );
            }

            rs.close();

            ps.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}