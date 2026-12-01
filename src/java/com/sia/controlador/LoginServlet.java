
package com.sia.controlador;

import com.sia.config.ConexionBD;
import com.sia.seguridad.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        if (correo == null || password == null
                || correo.isBlank() || password.isBlank()) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Ingrese el correo y la contraseña."
            );
            return;
        }

        String sql = "SELECT id_usuario, nombre, password_hash "
                   + "FROM usuarios WHERE correo = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "No fue posible conectar con la base de datos."
                );
                return;
            }

            try (PreparedStatement consulta =
                    conexion.prepareStatement(sql)) {

                consulta.setString(1, correo.trim());

                try (ResultSet resultado = consulta.executeQuery()) {

                    if (resultado.next()) {

                        String hashGuardado =
                                resultado.getString("password_hash");

                        if (PasswordUtil.verificarPassword(
                                password, hashGuardado)) {

                            HttpSession sesion = request.getSession(true);

                            sesion.setAttribute(
                                    "idUsuario",
                                    resultado.getInt("id_usuario")
                            );

                            sesion.setAttribute(
                                    "nombreUsuario",
                                    resultado.getString("nombre")
                            );

                            response.sendRedirect(
                                    request.getContextPath() + "/index.jsp"
                            );

                            return;
                        }
                    }
                }
            }

            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Correo o contraseña incorrectos."
            );

        } catch (SQLException e) {

            log("Error durante el inicio de sesión.", e);

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Ocurrió un error al validar las credenciales."
            );
        }
    }
}
