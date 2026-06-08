<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.sgi.modelo.Usuario" %>
<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<%--
    JSP: registroUsuario.jsp
    Módulo: Registro de Usuario - SGI Insta Stock
    Descripción: Formulario de registro con métodos GET y POST.
                 Muestra la lista de usuarios registrados.
                 Utiliza elementos JSP: scriptlets, expresiones, directivas, JSTL.
    Autor: Laura Stefany Alfonso Ladino
    Versión: 1.1 (Corregida)
--%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>InstaStock - Registro de Usuarios</title>
</head>
<body>

    <h2>Sistema de Gestión de Inventarios - InstaStock</h2>
    <h3>Módulo: Registrar Nuevo Usuario</h3>

    <%-- Bloque para mostrar mensajes de error --%>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color: red; font-weight: bold;"><%= request.getAttribute("error") %></p>
    <% } %>

    <%-- Bloque para mostrar mensajes de éxito --%>
    <% if (request.getAttribute("mensaje") != null) { %>
        <p style="color: green; font-weight: bold;"><%= request.getAttribute("mensaje") %></p>
    <% } %>

    <hr>

    <%-- Formulario con action dinámico y seguro para Tomcat --%>
    <form action="${pageContext.request.contextPath}/RegistroUsuarioServlet" method="POST">
        
        <label for="nombreUsuario">Nombre del Usuario:</label><br>
        <input type="text" id="nombreUsuario" name="txtNombreUsuario" required><br><br>

        <label for="identificacion">Documento de Identificación:</label><br>
        <input type="text" id="identificacion" name="txtIdentificacion" required><br><br>

        <label for="correoElectronico">Correo Electrónico:</label><br>
        <input type="email" id="correoElectronico" name="txtCorreoElectronico" required><br><br>

        <label for="telefono">Teléfono de Contacto:</label><br>
        <input type="tel" id="telefono" name="txtTelefono"><br><br>

        <label for="contrasena">Contraseña de Acceso:</label><br>
        <input type="password" id="contrasena" name="txtContrasena" required><br><br>

        <label for="rol">Rol en la Tienda:</label><br>
        <select id="rol" name="txtRol">
            <option value="Administrador">Administrador</option>
            <option value="Almacenista">Almacenista</option>
            <option value="Cajero">Cajero</option>
        </select><br><br>

        <button type="submit">Registrar e Ingresar al Sistema</button>
    </form>

</body>
</html>