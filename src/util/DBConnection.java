package util;

import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jobportal",
                    "root",
                    "Harshad@1234"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}