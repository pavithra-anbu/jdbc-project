package com.jdbc.connection;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Centralizes JDBC connection creation.
 *
 * This is a singleton around the DB configuration (url/username/password),
 * read once from config.properties on the classpath. A fresh {@link Connection}
 * is handed out on every call to {@link #getConnection()} so that callers can
 * use it inside their own try-with-resources block and close it deterministically
 * per operation - this avoids sharing one long-lived connection across unrelated
 * repository calls.
 */
public final class DBConnectionUtil {

    private static final String CONFIG_FILE = "config.properties";

    private static DBConnectionUtil instance;

    private final String url;
    private final String username;
    private final String password;

    private DBConnectionUtil() {
        Properties properties = loadProperties();
        this.url = properties.getProperty("db.url");
        this.username = properties.getProperty("db.username");
        this.password = properties.getProperty("db.password");
        String driver = properties.getProperty("db.driver");

        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("JDBC driver class not found: " + driver, e);
        }
    }

    /**
     * Returns the single shared instance of this utility (holding the DB config).
     */
    public static synchronized DBConnectionUtil getInstance() {
        if (instance == null) {
            instance = new DBConnectionUtil();
        }
        return instance;
    }

    /**
     * Opens and returns a brand-new JDBC connection using the configured credentials.
     * Callers are responsible for closing this connection (ideally via try-with-resources).
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    private Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream inputStream = DBConnectionUtil.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {
            if (inputStream == null) {
                throw new IllegalStateException("Unable to find " + CONFIG_FILE + " on the classpath");
            }
            properties.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load " + CONFIG_FILE, e);
        }
        return properties;
    }
}
