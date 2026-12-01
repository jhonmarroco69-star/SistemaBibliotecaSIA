
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>SIA | Crear Nueva Cuenta</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/CSS/estilos.css">
</head>
<body>

    <!-- Contenedor del formulario de registro -->
    <div class="login-card">

        <!-- Encabezado informativo -->
        <div class="login-header">
            <h1>Crear Nueva Cuenta</h1>
            <p>Cree su cuenta para acceder al sistema y a los cursos cortos</p>
        </div>

        <!-- Formulario de registro -->
        <form action="${pageContext.request.contextPath}/RegistroServlet" method="post">

            <!-- Campo de nombre -->
            <div class="form-group">
                <label for="nombre">Nombre</label>
                <input
                    type="text"
                    id="nombre"
                    name="nombre"
                    class="form-control"
                    placeholder="Ingrese su nombre completo"
                    required>
            </div>

            <!-- Campo de apellido -->
            <div class="form-group">
                <label for="apellido">Apellido</label>
                <input
                    type="text"
                    id="apellido"
                    name="apellido"
                    class="form-control"
                    placeholder="Ingrese su apellido"
                    required>
            </div>

            
<!-- Campo de correo electrónico -->
<div class="form-group">
    <label for="correo">Correo Electrónico</label>
    <input
        type="email"
        id="correo"
        name="correo"
        class="form-control"
        placeholder="Ej: usuario@dominio.com"
        required>
</div>


            <!-- Campo de contraseña -->
            <div class="form-group">
                <label for="password">Contraseña</label>
                <input
                    type="password"
                    id="password"
                    name="password"
                    class="form-control"
                    placeholder="Ingrese su contraseña"
                    required>
            </div>

            <!-- Opción para recordar sesión -->
            <div class="form-actions">
                <label class="remmeber-me">
                    <input type="checkbox" name="remember">
                    <span>Recordar sesión</span>
                </label>
            </div>

            <!-- Botón para crear cuenta -->
            <button type="submit" class="btn-submit">
                Crear Cuenta
            </button>

            <!-- Pie de página -->
            <footer class="login-footer">
                <p>Derechos reservados &copy; 2023</p>
            </footer>

        </form>
    </div>

</body>
</html>
 