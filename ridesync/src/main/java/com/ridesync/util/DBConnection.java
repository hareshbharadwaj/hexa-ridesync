package com.ridesync.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection connection;
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) connection = DriverManager.getConnection(PropertyUtil.getPropertyString());
        return connection;
    }
    public static void closeConnection() {
        if (connection != null) try { if (!connection.isClosed()) connection.close(); }
        catch (SQLException e) { System.out.println("Error closing connection: " + e.getMessage()); }
    }
}
