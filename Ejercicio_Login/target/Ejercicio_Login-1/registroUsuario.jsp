<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Registro de Usuario</title>
        <link rel="stylesheet" href="css/estilo.css">
    </head>
    <body class="fondo">
        <div class="login-container">
            <h2>Registrar Usuario</h2>
            <form action="ServletUsuarios" method="post">
                <input type="hidden" name="accion" value="registrar">
                <input type="text" name="id" placeholder="Identificación" required>
                <input type="text" name="nombre" placeholder="Nombre completo" required>
                <input type="email" name="correo" placeholder="Correo electrónico" required>
                <input type="password" name="contrasena" placeholder="Contraseña" required>
                <button type="submit">Registrar</button>
            </form>
            <p><a href="login.jsp">Volver al Login</a></p>
        </div>
    </body>
</html>
