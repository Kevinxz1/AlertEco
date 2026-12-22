/*package Dominio;

import java.util.Objects;

public class Administrador extends Usuario {

    private String nivelAcceso;

    //sin parametros
    public Administrador() {
        this("Total");
    }

    //constructor parametrizado
    public Administrador(String nivelAcceso) {
        super();
        this.nivelAcceso = "Total";
        setNivelAcceso(nivelAcceso);
    }

    public Administrador(int idUsuario, String nombresYApellidos, String correoElectronico,
                         String telefonoDeContacto, String sectorDireccion, String contrasena,
                         String estadoDeLaCuenta) {
        this(idUsuario, nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta, "Total");
    }

    public Administrador(int idUsuario, String nombresYApellidos, String correoElectronico,
                         String telefonoDeContacto, String sectorDireccion, String contrasena,
                         String estadoDeLaCuenta, String nivelAcceso) {
        super(idUsuario, nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta);
        this.nivelAcceso = "Total";
        setNivelAcceso(nivelAcceso);
    }

    //Constructor copia
    public Administrador(Administrador otro) {
        this(otro != null ? otro.getIdUsuario() : 1,
                otro != null ? otro.getNombresYApellidos() : "Sin nombre",
                otro != null ? otro.getCorreoElectronico() : "correo@alerteco.com",
                otro != null ? otro.getTelefonoDeContacto() : "0999999999",
                otro != null ? otro.getSectorDireccion() : "Sin sector",
                otro != null ? otro.getContrasena() : "Admin1234",
                otro != null ? otro.getEstadoDeLaCuenta() : "Activo",
                otro != null ? otro.nivelAcceso : "Total");
    }

    //Get
    public String getNivelAcceso() {
        return nivelAcceso;
    }

    //Set
    public void setNivelAcceso(String nivelAcceso) {
        if (nivelAcceso != null && !nivelAcceso.trim().isEmpty()) {
            this.nivelAcceso = nivelAcceso;
        } else {
            System.out.println("Error: El nivel de acceso no puede estar vacío.");
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Administrador)) {
            return false;
        }
        Administrador otro = (Administrador) obj;
        return super.equals(otro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), Administrador.class);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\n- Rol: Administrador" +
                "\n- Nivel de Acceso: " + nivelAcceso;
    }
}*/