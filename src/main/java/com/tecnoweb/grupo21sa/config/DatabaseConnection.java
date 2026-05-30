package com.tecnoweb.grupo21sa.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String DRIVER = "jdbc:postgresql://";
    private Connection connection;
    private final String url;
    private final String user;
    private final String password;

    public DatabaseConnection(String user, String password, String host, String port, String dbName) {
        this.user     = user;
        this.password = password;
        this.url      = DRIVER + host + ":" + port + "/" + dbName;
    }

    public Connection openConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(url, user, password);
                System.out.println("[DB] Conexion establecida: " + url);
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] No se pudo conectar: " + e.getMessage());
        }
        return connection;
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DB] Conexion cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Error al cerrar conexion: " + e.getMessage());
        }
    }

    public Connection getConnection() {
        return connection;
    }
}
