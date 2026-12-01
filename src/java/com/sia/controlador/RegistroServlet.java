
package com.sia.controlador;

import com.sia.dao.UsuarioDAO;
import com.sia.modelo.Usuario;
import com.sia.seguridad.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "RegistroServlet", urlPatterns = {"/RegistroServlet"})
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        if (nombre == null || apellido == null
                || correo == null || password == null
                || nombre.isBlank() || apellido.isBlank()
                || correo.isBlank() || password.isBlank()) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Todos los campos son obligatorios."
            );
            return;
        }

        String passwordHash = PasswordUtil.hashPassword(password);

        Usuario usuario = new Usuario(
                nombre.trim(),
                apellido.trim(),
                correo.trim(),
                passwordHash
        );

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        if (usuarioDAO.registrarUsuario(usuario)) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp?registro=exitoso"
            );
        } else {
            response.sendError(
                    HttpServletResponse.SC_CONFLICT,
                    "No fue posible registrar el usuario. Verifique el correo."
            );
        }
    }
}
