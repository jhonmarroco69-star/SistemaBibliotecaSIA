
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>SIA | Iniciar Sesión</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/public/CSS/estilos.css">
</head>
<body>

    <div class="login-card">

        <div class="login-header">
            <h1>Iniciar Sesión</h1>
            <p>Ingrese sus credenciales para acceder al sistema</p>
        </div>

        <form action="${pageContext.request.contextPath}/LoginServlet" method="post">

            <div class="form-group">
                <label for="correo">Correo Electrónico</label>
                <input type="email"
                       id="correo"
                       name="correo"
                       class="form-control"
                       placeholder="Ingrese su correo electrónico"
                       required>
            </div>

            <div class="form-group">
                <label for="password">Contraseña</label>
                <input type="password"
                       id="password"
                       name="password"
                       class="form-control"
                       placeholder="Ingrese su contraseña"
                       required>
            </div>

            <button type="submit" class="btn-submit">
                Iniciar Sesión
            </button>

            <footer class="login-footer">
                <p>¿No tiene una cuenta? 
                    <a href="${pageContext.request.contextPath}/registro.jsp">
                        Crear cuenta
                    </a>
                </p>
            </footer>

        </form>
    </div>

</body>
</html>
