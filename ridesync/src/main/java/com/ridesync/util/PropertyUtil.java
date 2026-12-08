package com.ridesync.util;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtil {
    public static String getPropertyString() { return getPropertyString("db.properties"); }
    public static String getPropertyString(String filePath) {
        Properties props = new Properties();
        try (FileInputStream input = new FileInputStream(filePath)) { props.load(input); }
        catch (IOException e) { throw new RuntimeException("Could not read " + filePath, e); }
        String host = props.getProperty("hostname", "127.0.0.1");
        String port = props.getProperty("port", "3306");
        String dbName = props.getProperty("dbname", "RideSyncDB");
        String user = props.getProperty("username", "root");
        String password = props.getProperty("password", "");
        return "jdbc:mysql://" + host + ":" + port + "/" + dbName + "?user=" + user + "&password=" + password;
    }
}
