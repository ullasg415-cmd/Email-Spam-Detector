package gui;

import model.EmailAlert;
import service.AlertService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {

    JTable table;

    DefaultTableModel model;

    public DashboardFrame() {

        // Window title
        setTitle("Email Spam Detector - Dashboard");

        // Window size
        setSize(900, 500);

        // Close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center screen
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15,15,15,15)
        );

        // Title
        JLabel title = new JLabel(
                "EMAIL ALERT DASHBOARD",
                SwingConstants.CENTER
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        mainPanel.add(title, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        JButton addBtn =
                new JButton("Add Alert");

        JButton allBtn =
                new JButton("View All Alerts");

        JButton spamBtn =
                new JButton("View SPAM Alerts");

        JButton sortBtn =
                new JButton("Sort by Alert Type");

        JButton logoutBtn =
                new JButton("Logout");

        buttonPanel.add(addBtn);
        buttonPanel.add(allBtn);
        buttonPanel.add(spamBtn);
        buttonPanel.add(sortBtn);
        buttonPanel.add(logoutBtn);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Table model
        model = new DefaultTableModel();

        model.setColumnIdentifiers(
                new String[]{
                        "Email ID",
                        "Alert Type",
                        "Content"
                }
        );

        // Table
        table = new JTable(model);

        table.setRowHeight(25);

        JScrollPane scrollPane =
                new JScrollPane(table);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Add panel
        add(mainPanel);

        // Button actions

        addBtn.addActionListener(e -> addAlert());

        allBtn.addActionListener(e ->
                loadData(AlertService.getAllAlerts()));

        spamBtn.addActionListener(e ->
                loadData(AlertService.getSpamAlerts()));

        sortBtn.addActionListener(e ->
                loadData(AlertService.getSortedAlerts()));

        logoutBtn.addActionListener(e -> {

            dispose();

            new LoginFrame();
        });

        setVisible(true);
    }

    // Add alert
    private void addAlert() {

        String email =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Email ID"
                );

        String message =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Alert Message\nExample:\nSPAM: Lottery Offer"
                );

        if (email == null || message == null) {
            return;
        }

        EmailAlert alert =
                new EmailAlert(email, message);

        AlertService.addAlert(alert);
        AlertService.printAlertsInConsole();

        JOptionPane.showMessageDialog(
                this,
                "Alert Added Successfully!"
        );

        loadData(AlertService.getAllAlerts());
    }

    // Load data into table
    private void loadData(List<EmailAlert> list) {

        model.setRowCount(0);

        for (EmailAlert alert : list) {

            model.addRow(new Object[]{

                    alert.getEmailId(),

                    alert.getAlertType(),

                    alert.getContent()
            });
        }
    }
}