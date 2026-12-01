package com.dbproject;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Opens connections to MySQL.
 * The URL, user name and password live in db.properties (project folder),
 * so they are never hard-coded in the Java code.
 */
public final class Database {

    private static final Properties PROPS = new Properties();

    static {
        try (FileInputStream in = new FileInputStream("db.properties")) {
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException(
                "Could not read db.properties. Open the project folder itself in VS Code, "
                + "so that db.properties is in the top level of the workspace.", e);
        }
    }

    private Database() { }

    /** Step 1 of JDBC: open a connection. Always close it (try-with-resources does this). */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            PROPS.getProperty("db.url"),
            PROPS.getProperty("db.user"),
            PROPS.getProperty("db.password"));
    }
}