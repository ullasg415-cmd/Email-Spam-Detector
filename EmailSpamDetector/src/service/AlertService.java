package service;

import database.DBConnection;
import model.EmailAlert;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AlertService {

    // Add alert to database
    public static void addAlert(EmailAlert alert) {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "INSERT INTO alerts(emailId, alertType, content) VALUES(?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, alert.getEmailId());

            ps.setString(2, alert.getAlertType());

            ps.setString(3, alert.getContent());

            ps.executeUpdate();

            System.out.println("Alert Added To Database!");

            ps.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Get all alerts
    public static List<EmailAlert> getAllAlerts() {

        List<EmailAlert> list = new ArrayList<>();

        try {

            Connection conn = DBConnection.connect();

            String sql = "SELECT * FROM alerts";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String email =
                        rs.getString("emailId");

                String fullMessage =
                        rs.getString("alertType")
                                + ": "
                                + rs.getString("content");

                list.add(
                        new EmailAlert(email, fullMessage)
                );
            }

            rs.close();

            ps.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // Get only SPAM alerts
    public static List<EmailAlert> getSpamAlerts() {

        List<EmailAlert> spamList =
                new ArrayList<>();

        for (EmailAlert alert : getAllAlerts()) {

            if (alert.getAlertType()
                    .equalsIgnoreCase("SPAM")) {

                spamList.add(alert);
            }
        }

        return spamList;
    }

    // Sort alerts
    public static List<EmailAlert> getSortedAlerts() {

        List<EmailAlert> list =
                getAllAlerts();

        Collections.sort(list);

        return list;
    }

    // Print alerts from database in terminal
    public static void printAlertsInConsole() {

        List<EmailAlert> list =
                getAllAlerts();

        System.out.println("\n===== ALERTS DATABASE DATA =====");

        for (EmailAlert alert : list) {

            System.out.println(alert);
        }

        System.out.println("================================");
    }
}