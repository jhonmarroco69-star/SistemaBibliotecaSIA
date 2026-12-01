
package com.sia.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    public static Connection conectar() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String host = obtenerVariable("DB_HOST");
            String port = System.getenv().getOrDefault("DB_PORT", "4000");
            String user = obtenerVariable("DB_USER");
            String password = obtenerVariable("DB_PASSWORD");
            String database = obtenerVariable("DB_NAME");
            String ssl = System.getenv().getOrDefault(
                "DB_SSL", "VERIFY_IDENTITY"
            );

            String url = "jdbc:mysql://" + host + ":" + port + "/"
                    + database
                    + "?sslMode=" + ssl
                    + "&tlsVersions=TLSv1.2,TLSv1.3";

            Connection conexion = DriverManager.getConnection(
                url, user, password
            );

            System.out.println("Conexion a TiDB exitosa.");

            return conexion;

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Error al conectar con TiDB: "
                    + e.getMessage());

            return null;
        }
    }

    private static String obtenerVariable(String nombre)
            throws SQLException {

        String valor = System.getenv(nombre);

        if (valor == null || valor.trim().isEmpty()) {
            throw new SQLException(
                "No se ha configurado la variable: " + nombre
            );
        }

        return valor;
    }
}
