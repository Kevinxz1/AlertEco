package Dominio;

import java.util.Objects;

public class LugarDeAcopio {

    private static int contadorLugares = 0;

    private final int idDelLugar;
    private String nombreDelCentroDeAcopio;
    private String direccion;
    private Sector sector;
    private String horarioDeAtencion;
    private String materialesAceptados;
    private EstadoAcopio estado;

    public LugarDeAcopio() {
        this("Punto Eco Norte", "Av. Amazonas y Naciones Unidas", Sector.LA_CAROLINA,
                "Lunes a Sábado 08:00 - 17:00", "Plástico, Vidrio, Papel", EstadoAcopio.DISPONIBLE);
    }

    public LugarDeAcopio(String nombreDelCentroDeAcopio, String direccion, Sector sector,
                         String horarioDeAtencion, String materialesAceptados, EstadoAcopio estado) {
        contadorLugares++;
        this.idDelLugar = contadorLugares;
        this.nombreDelCentroDeAcopio = "Punto Eco Norte";
        this.direccion = "Av. Amazonas y Naciones Unidas";
        this.sector = Sector.LA_CAROLINA;
        this.horarioDeAtencion = "Lunes a Sábado 08:00 - 17:00";
        this.materialesAceptados = "Plástico, Vidrio, Papel";
        this.estado = EstadoAcopio.DISPONIBLE;

        setNombreDelCentroDeAcopio(nombreDelCentroDeAcopio);
        setDireccion(direccion);
        setSector(sector);
        setHorarioDeAtencion(horarioDeAtencion);
        setMaterialesAceptados(materialesAceptados);
        setEstado(estado);
    }

    public static int getContadorLugares() {
        return contadorLugares;
    }

    public int getIdDelLugar() {
        return idDelLugar;
    }

    public String getNombreDelCentroDeAcopio() {
        return nombreDelCentroDeAcopio;
    }

    public String getDireccion() {
        return direccion;
    }

    public Sector getSector() {
        return sector;
    }

    public String getHorarioDeAtencion() {
        return horarioDeAtencion;
    }

    public String getMaterialesAceptados() {
        return materialesAceptados;
    }

    public EstadoAcopio getEstado() {
        return estado;
    }

    public void setNombreDelCentroDeAcopio(String nombreDelCentroDeAcopio) {
        if (nombreDelCentroDeAcopio != null && !nombreDelCentroDeAcopio.trim().isEmpty()) {
            this.nombreDelCentroDeAcopio = nombreDelCentroDeAcopio;
        } else {
            System.out.println("Error: El nombre del centro de acopio no puede estar vacío.");
        }
    }

    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.trim().isEmpty()) {
            this.direccion = direccion;
        } else {
            System.out.println("Error: La dirección no puede estar vacía.");
        }
    }

    public void setSector(Sector sector) {
        if (sector != null) {
            this.sector = sector;
        } else {
            System.out.println("Error: El sector no puede ser nulo.");
        }
    }

    public void setHorarioDeAtencion(String horarioDeAtencion) {
        if (horarioDeAtencion != null && !horarioDeAtencion.trim().isEmpty()) {
            this.horarioDeAtencion = horarioDeAtencion;
        } else {
            System.out.println("Error: El horario de atención no puede estar vacío.");
        }
    }

    public void setMaterialesAceptados(String materialesAceptados) {
        if (materialesAceptados != null && !materialesAceptados.trim().isEmpty()) {
            this.materialesAceptados = materialesAceptados;
        } else {
            System.out.println("Error: Los materiales aceptados no pueden estar vacíos.");
        }
    }

    public void setEstado(EstadoAcopio estado) {
        if (estado != null) {
            this.estado = estado;
        } else {
            System.out.println("Error: El estado del lugar de acopio no puede ser nulo.");
        }
    }

    public void activar() {
        this.estado = EstadoAcopio.DISPONIBLE;
    }

    public void desactivar() {
        this.estado = EstadoAcopio.LLENO;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LugarDeAcopio)) {
            return false;
        }
        LugarDeAcopio otro = (LugarDeAcopio) obj;
        return this.idDelLugar == otro.idDelLugar;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDelLugar);
    }

    @Override
    public String toString() {
        return "Datos del Lugar de Acopio:" +
                "\n- ID del Lugar: " + idDelLugar +
                "\n- Nombre del Centro de Acopio: " + nombreDelCentroDeAcopio +
                "\n- Dirección: " + direccion +
                "\n- Sector: " + sector +
                "\n- Horario de Atención: " + horarioDeAtencion +
                "\n- Materiales Aceptados: " + materialesAceptados +
                "\n- Estado: " + estado;
    }
}