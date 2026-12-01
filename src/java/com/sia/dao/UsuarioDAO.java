package com.sia.dao;

import com.sia.config.ConexionBD;
import com.sia.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsuarioDAO {

    public boolean registrarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuarios "
                + "(nombre, apellido, correo, password_hash) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, usuario.getNombre());
            consulta.setString(2, usuario.getApellido());
            consulta.setString(3, usuario.getCorreo());
            consulta.setString(4, usuario.getPasswordHash());

            int resultado = consulta.executeUpdate();

            return resultado > 0;

        } catch (SQLException e) {

            System.out.println("Error al registrar usuario: "
                    + e.getMessage());

            return false;
        }
    }
}