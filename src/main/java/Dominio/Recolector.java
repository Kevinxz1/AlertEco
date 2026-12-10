package Dominio;

import java.util.Objects;

public class Recolector extends Usuario {

    private String zonaAsignada;

    //sin parametros
    public Recolector() {
        this("Centro Norte");
    }

    //constructor parametrizado
    public Recolector(String zonaAsignada) {
        super();
        this.zonaAsignada = "Centro Norte";
        setZonaAsignada(zonaAsignada);
    }

    public Recolector(int idUsuario, String nombresYApellidos, String correoElectronico,
                      String telefonoDeContacto, String sectorDireccion, String contrasena,
                      String estadoDeLaCuenta) {
        this(idUsuario, nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta, "Centro Norte");
    }

    public Recolector(int idUsuario, String nombresYApellidos, String correoElectronico,
                      String telefonoDeContacto, String sectorDireccion, String contrasena,
                      String estadoDeLaCuenta, String zonaAsignada) {
        super(idUsuario, nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta);
        this.zonaAsignada = "Centro Norte";
        setZonaAsignada(zonaAsignada);
    }

    //Constructor copia
    public Recolector(Recolector otro) {
        this(otro != null ? otro.getIdUsuario() : 1,
                otro != null ? otro.getNombresYApellidos() : "Kevin Galeas",
                otro != null ? otro.getCorreoElectronico() : "kevin@gmail.com",
                otro != null ? otro.getTelefonoDeContacto() : "0999999999",
                otro != null ? otro.getSectorDireccion() : "Centro Norte",
                otro != null ? otro.getContrasena() : "12345678",
                otro != null ? otro.getEstadoDeLaCuenta() : "Activo",
                otro != null ? otro.zonaAsignada : "Centro Norte");
    }

    //Get
    public String getZonaAsignada() {
        return zonaAsignada;
    }

    //Set
    public void setZonaAsignada(String zonaAsignada) {
        if (zonaAsignada != null && !zonaAsignada.trim().isEmpty()) {
            this.zonaAsignada = zonaAsignada;
        } else {
            System.out.println("Error: La zona asignada no puede estar vacía.");
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Recolector)) {
            return false;
        }
        Recolector otro = (Recolector) obj;
        return super.equals(otro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), Recolector.class);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\n- Rol: Recolector" +
                "\n- Zona Asignada: " + zonaAsignada;
    }
}