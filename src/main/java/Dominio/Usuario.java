package Dominio;

import java.util.Objects;

public abstract class Usuario {

    public static final int LONGITUD_MINIMA_CONTRASENA = 8;

    private static int contadorUsuarios = 0;

    protected final int idUsuario;
    protected String nombresYApellidos;
    protected String correoElectronico;
    protected String telefonoDeContacto;
    protected String sectorDireccion;
    protected String contrasena;
    protected String estadoDeLaCuenta;

    public Usuario() {
        this("Kevin Galeas", "kevin@gmail.com", "0999999999",
                "Centro Norte", "12345678", "Activo");
    }

    public Usuario(String nombresYApellidos, String correoElectronico,
                   String telefonoDeContacto, String sectorDireccion, String contrasena,
                   String estadoDeLaCuenta) {
        contadorUsuarios++;
        this.idUsuario = contadorUsuarios;
        this.nombresYApellidos = "Kevin Galeas";
        this.correoElectronico = "kevin@gmail.com";
        this.telefonoDeContacto = "0999999999";
        this.sectorDireccion = "Centro Norte";
        this.contrasena = "12345678";
        this.estadoDeLaCuenta = "Activo";

        setNombresYApellidos(nombresYApellidos);
        setCorreoElectronico(correoElectronico);
        setTelefonoDeContacto(telefonoDeContacto);
        setSectorDireccion(sectorDireccion);
        setContrasena(contrasena);
        setEstadoDeLaCuenta(estadoDeLaCuenta);
    }

    public static int getContadorUsuarios() {
        return contadorUsuarios;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombresYApellidos() {
        return nombresYApellidos;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getTelefonoDeContacto() {
        return telefonoDeContacto;
    }

    public String getSectorDireccion() {
        return sectorDireccion;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getEstadoDeLaCuenta() {
        return estadoDeLaCuenta;
    }

    public void setNombresYApellidos(String nombresYApellidos) {
        if (nombresYApellidos != null && !nombresYApellidos.trim().isEmpty()) {
            this.nombresYApellidos = nombresYApellidos;
        } else {
            System.out.println("Error: Los nombres y apellidos no pueden estar vacíos.");
        }
    }

    public void setCorreoElectronico(String correoElectronico) {
        if (correoElectronico != null && !correoElectronico.trim().isEmpty()) {
            this.correoElectronico = correoElectronico;
        } else {
            System.out.println("Error: El correo electrónico no puede estar vacío.");
        }
    }

    public void setTelefonoDeContacto(String telefonoDeContacto) {
        if (telefonoDeContacto != null && !telefonoDeContacto.trim().isEmpty()) {
            this.telefonoDeContacto = telefonoDeContacto;
        } else {
            System.out.println("Error: El teléfono de contacto no puede estar vacío.");
        }
    }

    public void setSectorDireccion(String sectorDireccion) {
        if (sectorDireccion != null && !sectorDireccion.trim().isEmpty()) {
            this.sectorDireccion = sectorDireccion;
        } else {
            System.out.println("Error: El sector o dirección no puede estar vacío.");
        }
    }

    public void setContrasena(String contrasena) {
        if (contrasena != null && contrasena.length() >= LONGITUD_MINIMA_CONTRASENA) {
            this.contrasena = contrasena;
        } else {
            System.out.println("Error: La contraseña debe tener al menos " + LONGITUD_MINIMA_CONTRASENA + " caracteres.");
        }
    }

    public void setEstadoDeLaCuenta(String estadoDeLaCuenta) {
        if (estadoDeLaCuenta != null && !estadoDeLaCuenta.trim().isEmpty()) {
            this.estadoDeLaCuenta = estadoDeLaCuenta;
        } else {
            System.out.println("Error: El estado de la cuenta no puede estar vacío.");
        }
    }

    public abstract String obtenerRol();

    public final boolean validarCredenciales(String correo, String contrasena) {
        return this.correoElectronico != null && correo != null
                && this.correoElectronico.equalsIgnoreCase(correo.trim())
                && this.contrasena != null && this.contrasena.equals(contrasena);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Usuario)) {
            return false;
        }
        Usuario otro = (Usuario) obj;
        return this.idUsuario == otro.idUsuario;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario);
    }

    @Override
    public String toString() {
        return "Datos del Usuario:" +
                "\n- ID: " + idUsuario +
                "\n- Rol: " + obtenerRol() +
                "\n- Nombres y Apellidos: " + nombresYApellidos +
                "\n- Correo Electrónico: " + correoElectronico +
                "\n- Teléfono: " + telefonoDeContacto +
                "\n- Sector / Dirección: " + sectorDireccion +
                "\n- Estado de la Cuenta: " + estadoDeLaCuenta;
    }
}