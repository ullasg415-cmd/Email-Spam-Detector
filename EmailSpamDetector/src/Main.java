import database.DatabaseSetup;
import gui.LoginFrame;

public class Main {

    public static void main(String[] args) {

        DatabaseSetup.initializeDatabase();

        new LoginFrame();
    }
}