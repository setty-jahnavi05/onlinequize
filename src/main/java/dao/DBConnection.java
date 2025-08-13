package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/onlinequiz"; // Change db name if needed
    private static final String USER = "root"; // Your DB username
    private static final String PASSWORD = "janu"; // Your DB password

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // For MySQL 8+
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
