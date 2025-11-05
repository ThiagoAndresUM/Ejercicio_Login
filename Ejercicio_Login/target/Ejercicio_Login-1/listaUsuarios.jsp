<%@page import="Modelo.Usuario"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Modelo.GestionarUsuarios"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Modelo.Usuario usuario = (Modelo.Usuario) session.getAttribute("usuario");
    if (usuario == null || !usuario.getRol().equals("admin")) {
        response.sendRedirect("login.jsp");
        return;
    }

    String ruta = application.getRealPath("/data/usuarios.txt");
    GestionarUsuarios gestor = new GestionarUsuarios(ruta);
    ArrayList<Usuario> lista = gestor.getUsuarios();
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Lista de Usuarios</title>
        <link rel="stylesheet" href="css/estilo.css">
    </head>
    <body class="fondo">
        <div class="tabla-container">
            <h2>Usuarios Registrados</h2>
            <table>
                <tr><th>ID</th><th>Nombre</th><th>Correo</th><th>Acción</th></tr>
                        <% for (Usuario u : lista) {%>
                <tr>
                    <td><%= u.getId()%></td>
                    <td><%= u.getNombre()%></td>
                    <td><%= u.getCorreo()%></td>
                    <td>
                        <form action="ServletUsuarios" method="post" style="display:inline;">
                            <input type="hidden" name="accion" value="eliminar">
                            <input type="hidden" name="id" value="<%= u.getId()%>">
                            <button type="submit" class="btn-eliminar">Eliminar</button>
                        </form>
                    </td>
                </tr>
                <% }%>
            </table>
        </div>
    </body>
</html>