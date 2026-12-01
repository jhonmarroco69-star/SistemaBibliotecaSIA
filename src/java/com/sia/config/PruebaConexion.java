
package com.sia.config;

import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        Connection conexion = ConexionBD.conectar();

        if (conexion != null) {

            System.out.println("PRUEBA EXITOSA");
            System.out.println("Java esta conectado a TiDB Cloud.");

            try {
                conexion.close();
                System.out.println("Conexion cerrada correctamente.");

            } catch (Exception e) {
                System.out.println("Error al cerrar: " + e.getMessage());
            }

        } else {

            System.out.println("PRUEBA FALLIDA");
            System.out.println("No fue posible conectar con TiDB Cloud.");
        }
    }
}
