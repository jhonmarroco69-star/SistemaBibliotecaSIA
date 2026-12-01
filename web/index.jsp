
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String nombreUsuario = (String) session.getAttribute("nombreUsuario");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>SIA | Sistema de Información Académica</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #102b46, #176b87);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .container {
            background: white;
            width: 100%;
            max-width: 650px;
            padding: 45px 30px;
            border-radius: 15px;
            text-align: center;
            box-shadow: 0 10px 30px rgba(0,0,0,0.25);
        }

        h1 {
            color: #163c59;
            margin-bottom: 15px;
        }

        p {
            color: #555;
            line-height: 1.6;
        }

        .buttons {
            display: flex;
            justify-content: center;
            gap: 15px;
            flex-wrap: wrap;
            margin-top: 30px;
        }

        .btn {
            display: inline-block;
            padding: 14px 25px;
            border-radius: 7px;
            text-decoration: none;
            font-weight: bold;
        }

        .login {
            background: #176b87;
            color: white;
        }

        .register {
            background: #e8eef2;
            color: #163c59;
        }

        .welcome {
            margin-top: 25px;
            padding: 20px;
            background: #e8f4f8;
            border-radius: 10px;
            color: #163c59;
        }

        footer {
            margin-top: 35px;
            font-size: 13px;
            color: #888;
        }
    </style>
</head>

<body>

    <div class="container">

        <h1>SIA</h1>

        <h2>Sistema de Información Académica</h2>

        <% if (nombreUsuario != null) { %>

            
<div class="welcome">
    <h2>¡Bienvenido, ${sessionScope.nombreUsuario}!</h2>

    <p>
        Has iniciado sesión correctamente.
        Ya puedes acceder a la plataforma académica.
    </p>

    <form action="${pageContext.request.contextPath}/CerrarSesionServlet"
          method="POST"
          style="margin-top: 25px;">

        <button type="submit"
                style="background: #c0392b;
                       color: white;
                       padding: 14px 25px;
                       border: none;
                       border-radius: 7px;
                       font-weight: bold;
                       cursor: pointer;">

            Cerrar Sesión

        </button>

    </form>
</div>


        <% } else { %>

            <p>
                Bienvenido a nuestra plataforma académica.
                Acceda al sistema para gestionar su información
                y consultar los cursos disponibles.
            </p>

            <div class="buttons">

                <a class="btn login"
                   href="${pageContext.request.contextPath}/login.jsp">
                    Iniciar Sesión
                </a>

                <a class="btn register"
                   href="${pageContext.request.contextPath}/registro.jsp">
                    Crear Cuenta
                </a>

            </div>

        <% } %>

        <footer>
            Sistema de Información Académica SIA
            <br>
            Proyecto de formación SENA
        </footer>

    </div>

</body>
</html>
