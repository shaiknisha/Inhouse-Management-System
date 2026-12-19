package Inhouse;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnection {
    public Connection mkDataBase() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Inhouse", "root", "@456");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public boolean authenticateUser(String username, String password) {
        Connection connection = null;
        PreparedStatement pst = null;
        ResultSet resultSet = null;
        try {
            connection = mkDataBase();
            pst = connection.prepareStatement("SELECT * FROM ADMIN WHERE loginid=? AND password=?");
            pst.setString(1, username);
            pst.setString(2, password);
            resultSet = pst.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (pst != null) {
                    pst.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        // Example usage for testing database connection and authentication
        DBConnection dbConnection = new DBConnection();
        String testUsername = "3216";
        String testPassword = "abc";
        boolean isAuthenticated = dbConnection.authenticateUser(testUsername, testPassword);
        System.out.println("Authentication result: " + isAuthenticated);
    }
}