package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // SQLite database file
    private static final String URL =
            "jdbc:sqlite:spam_detector.db";

    // Connection method
    public static Connection connect() {

        Connection conn = null;

        try {

            // Load JDBC driver
            Class.forName("org.sqlite.JDBC");

            // Connect database
            conn = DriverManager.getConnection(URL);

            System.out.println("Database Connected!");

        } catch (Exception e) {

            e.printStackTrace();
        }

        return conn;
    }
}