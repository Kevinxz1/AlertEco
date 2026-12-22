package Dominio;

import java.util.Objects;

public class Recolector extends Usuario {

    private Zona zonaAsignada;

    public Recolector() {
        super();
        this.zonaAsignada = Zona.NORTE;
    }

    public Recolector(String nombresYApellidos, String correoElectronico,
                      String telefonoDeContacto, String sectorDireccion, String contrasena,
                      String estadoDeLaCuenta, Zona zonaAsignada) {
        super(nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta);
        this.zonaAsignada = Zona.NORTE;
        setZonaAsignada(zonaAsignada);
    }

    public Zona getZonaAsignada() {
        return zonaAsignada;
    }

    public void setZonaAsignada(Zona zonaAsignada) {
        if (zonaAsignada != null) {
            this.zonaAsignada = zonaAsignada;
        } else {
            System.out.println("Error: La zona asignada no puede ser nula.");
        }
    }

    @Override
    public String obtenerRol() {
        return "Recolector";
    }

    public boolean actualizarEstadoAcopio(LugarDeAcopio lugar, EstadoAcopio nuevoEstado) {
        if (lugar == null || nuevoEstado == null) {
            return false;
        }
        lugar.setEstado(nuevoEstado);
        return true;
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
                "\n- Zona Asignada: " + zonaAsignada;
    }
}