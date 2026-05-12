package database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void initializeDatabase() {

        try {

            Connection conn = DBConnection.connect();

            Statement stmt = conn.createStatement();

            // Users table
            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS users(" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "username TEXT UNIQUE," +
                            "password TEXT)"
            );

            // Alerts table
            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS alerts(" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "emailId TEXT," +
                            "alertType TEXT," +
                            "content TEXT)"
            );

            System.out.println("Tables Created Successfully!");

            stmt.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}