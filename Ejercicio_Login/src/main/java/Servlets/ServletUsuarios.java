/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import Modelo.GestionarUsuarios;
import Modelo.Usuario;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ServletUsuarios", urlPatterns = {"/ServletUsuarios"})
public class ServletUsuarios extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        String ruta = getServletContext().getRealPath("/data/usuarios.txt");
        GestionarUsuarios gestor = new GestionarUsuarios(ruta);

        if ("login".equals(accion)) {
            String correo = request.getParameter("correo");
            String password = request.getParameter("contrasena");

            Usuario usuario = gestor.buscarPorCorreoYPassword(correo, password);

            if (usuario != null) {
                // Guardar en SESIÓN
                HttpSession sesion = request.getSession();
                sesion.setAttribute("usuario", usuario);

                // VERIFICAR SI ES ADMIN
                if (usuario.getRol().equalsIgnoreCase("admin")) {
                    response.sendRedirect("listaUsuarios.jsp");
                } else {
                    response.sendRedirect("catalogoProductos.jsp");
                }

            } else {
                response.getWriter().println("<script>alert('Credenciales incorrectas'); window.location='login.jsp';</script>");
            }
        }

        if ("registrar".equals(accion)) {
            String id = request.getParameter("id");
            String nombre = request.getParameter("nombre");
            String correo = request.getParameter("correo");
            String password = request.getParameter("contrasena");

            // Por defecto, los nuevos usuarios NO SON ADMIN
            Usuario nuevo = new Usuario(id, nombre, correo, password, "usuario");
            gestor.agregar(nuevo);

            response.getWriter().println("<script>alert('Usuario registrado correctamente'); window.location='login.jsp';</script>");
        }
    }
}
