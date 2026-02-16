package com.airline.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/flightDB?useSSL=false&serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "eristofan";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = readConfig("DB_URL", "db.url", DEFAULT_URL);
            String user = readConfig("DB_USER", "db.user", DEFAULT_USER);
            String password = readConfig("DB_PASSWORD", "db.password", DEFAULT_PASSWORD);
            return DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            throw new IllegalStateException("Database connection failed", e);
        }
    }

    private static String readConfig(String envKey, String propertyKey, String defaultValue) {
        String env = System.getenv(envKey);
        if (env != null && !env.isBlank()) {
            return env;
        }

        String property = System.getProperty(propertyKey);
        if (property != null && !property.isBlank()) {
            return property;
        }

        return defaultValue;
    }
}
