<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Modelo.Usuario usuario = (Modelo.Usuario) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Catálogo de Productos</title>
        <link rel="stylesheet" href="css/catalogo.css">
    </head>
    <body>

        <header>
            <h1>Catálogo de Productos</h1>
            <p>Bienvenido, <strong><%= usuario.getNombre()%></strong></p>
            <a href="login.jsp" class="logout-btn">Cerrar sesión</a>
        </header>

        <section class="productos">
            <div class="card">
                <img src="https://cdn.pixabay.com/photo/2017/06/20/17/11/t-shirt-2423804_960_720.png" alt="Producto 1">
                <h3>Camiseta deportiva</h3>
                <p>$45.000</p>
                <button>Agregar al carrito</button>
            </div>
            <div class="card">
                <img src="https://cdn.pixabay.com/photo/2024/03/19/20/44/ai-generated-8644121_1280.png" alt="Producto 2">
                <h3>Zapatos running</h3>
                <p>$120.000</p>
                <button>Agregar al carrito</button>
            </div>
            <div class="card">
                <img src="https://cdn.pixabay.com/photo/2024/08/30/11/45/ai-generated-9009134_1280.jpg" alt="Producto 3">
                <h3>Buso deportivo</h3>
                <p>$90.000</p>
                <button>Agregar al carrito</button>
            </div>
        </section>

    </body>
</html>