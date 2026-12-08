package com.ejemplo.centromedicopokemon.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
// Aqui esta la conexion De la base de datos con el mysql

    private static final String URL = "jdbc:mysql://localhost:3306/pokecenter";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

