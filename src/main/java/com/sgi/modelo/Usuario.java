package com.sgi.modelo;

/** Modelo Usuario para el Software de Gestión de Inventario Insta Stock
 * Representa la información de contacto y las credenciales de acceso de un usuario del sistema 
 * @author Laura Stefany Alfonso Ladino
 * @version 1.0
 */
public class Usuario {
    private int idUsuario;
    private String nombreUsuario;
    private String identificacion;
    private String correoElectronico;
    private String telefono;        
    private String contrasena; 
    private String rol; // Administrador, Almacenista, Cajero 

    public Usuario(){
    }

    public Usuario(int idUsuario, String nombreUsuario, String identificacion, 
                   String correoElectronico, String telefono, String contrasena, String rol){
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.identificacion = identificacion;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
        this.contrasena = contrasena;
        this.rol = rol;
    }
    
    // Métodos Getter y Setter
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    // CORREGIDO: Ahora retorna la contraseña real y usa el estándar 'contrasena'
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; } 

    @Override
    public String toString() {
        return "Usuario{" +
               "idUsuario=" + idUsuario +
               ", nombreUsuario='" + nombreUsuario + '\'' +
               ", identificacion='" + identificacion + '\'' +
               ", correoElectronico='" + correoElectronico + '\'' +
               ", telefono='" + telefono + '\'' +
               ", contrasena='" + contrasena + '\'' +
               ", rol='" + rol + '\'' +
               '}';
    }
}