/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {

    private static final String URL = System.getenv().getOrDefault(
            "SAKILA_DB_URL",
            "jdbc:mysql://localhost:3306/sakila?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
    );
    private static final String USER = System.getenv().getOrDefault("SAKILA_DB_USER", "MelCastt");
    private static final String PASSWORD = System.getenv().getOrDefault("SAKILA_DB_PASSWORD", "MamaMAGUEVOMUSIC@67");

 
    private DatabaseConnection() {
    }


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}