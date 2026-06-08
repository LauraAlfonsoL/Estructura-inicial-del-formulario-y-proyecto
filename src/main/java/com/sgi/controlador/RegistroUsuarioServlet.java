package com.sgi.controlador;

import com.sgi.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RegistroUsuarioServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(true);

        @SuppressWarnings("unchecked")
        List<Usuario> listaUsuarios = (List<Usuario>) session.getAttribute("listaUsuarios");

        if (listaUsuarios == null) {
            listaUsuarios = new ArrayList<>();
            session.setAttribute("listaUsuarios", listaUsuarios);
        }

        request.setAttribute("usuarios", listaUsuarios);
      
        request.getRequestDispatcher("jsp/registroUsuario.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    
        String nombreUsuario = request.getParameter("txtNombreUsuario");
        String identificacion = request.getParameter("txtIdentificacion");
        String correoElectronico = request.getParameter("txtCorreoElectronico");
        String telefono = request.getParameter("txtTelefono");
        String contrasena = request.getParameter("txtContrasena"); 
        String rol = request.getParameter("txtRol");

  
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty() ||
            identificacion == null || identificacion.trim().isEmpty() ||
            correoElectronico == null || correoElectronico.trim().isEmpty() ||
            contrasena == null || contrasena.trim().isEmpty() ||
            rol == null || rol.trim().isEmpty()){

            request.setAttribute("error", "¡Por favor, diligencie todos los campos obligatorios!");
            request.getRequestDispatcher("jsp/registroUsuario.jsp").forward(request, response);
            return;
        }
    
        HttpSession session = request.getSession(true);
        @SuppressWarnings("unchecked")
        List<Usuario> listaUsuarios = (List<Usuario>) session.getAttribute("listaUsuarios");
        if (listaUsuarios == null) {
            listaUsuarios = new ArrayList<>();
        }

        boolean identificacionDuplicada = listaUsuarios.stream()
                .anyMatch(u -> u.getIdentificacion().equals(identificacion.trim()));

        if (identificacionDuplicada) {
            request.setAttribute("error", "Ya existe un usuario registrado con esta identificación.");
            request.getRequestDispatcher("jsp/registroUsuario.jsp").forward(request, response);
            return;
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setIdUsuario(listaUsuarios.size() + 1); 
        nuevoUsuario.setNombreUsuario(nombreUsuario.trim());
        nuevoUsuario.setIdentificacion(identificacion.trim());
        nuevoUsuario.setCorreoElectronico(correoElectronico.trim());
        nuevoUsuario.setTelefono(telefono != null ? telefono.trim() : "");
        nuevoUsuario.setContrasena(contrasena.trim()); 
        nuevoUsuario.setRol(rol); // Recibe: Administrador, Almacenista o Cajero

        listaUsuarios.add(nuevoUsuario);
        session.setAttribute("listaUsuarios", listaUsuarios);

        request.setAttribute("mensaje", "¡Usuario " + nombreUsuario.trim() + " registrado con éxito en InstaStock!");
        request.setAttribute("usuarios", listaUsuarios);

        request.getRequestDispatcher("jsp/registroUsuario.jsp").forward(request, response);
    }
}