package com.pharmacie.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/pharmacie_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Erreur : Driver MySQL introuvable !", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Petit test rapide (à exécuter une fois pour vérifier)
    public static void main(String[] args) {
        try (Connection c = getConnection()) {
            System.out.println("Connexion reussie a pharmacie_db !");
        } catch (SQLException e) {
            System.out.println("Echec de connexion : " + e.getMessage());
        }
    }
}
