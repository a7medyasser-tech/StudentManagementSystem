package studentmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection implements IDatabase {
    private static DatabaseConnection instance;  // Singleton instance
    private Connection connection;

    private final String URL = "jdbc:sqlserver://DESKTOP-02PJEMP;databaseName=StudentManagmentSystem;encrypt=true;trustServerCertificate=true;";
    private final String USER = "sa";
    private final String PASSWORD = "a7med2003";

    private DatabaseConnection() { // Constructor خاص فقط داخل الكلاس
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected!");
        } catch (SQLException e) {
            System.out.println("Connection Failed: " + e.getMessage());
        }
    }
    // الطريقة الوحيدة للحصول على نسخة واحدة من DatabaseConnection
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    @Override
    public Connection getConnection() {
        return connection;
    }

    @Override
    public void executeQuery(String query) {
        System.out.println("Executing query: " + query);
    }
}
