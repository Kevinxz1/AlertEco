package Dominio;

import java.util.Objects;

public class LugarDeAcopio {

    private int idDelLugar;
    private String nombreDelCentroDeAcopio;
    private String direccionSector;
    private String horarioDeAtencion;
    private String materialesAceptados;
    private String estado;

    public LugarDeAcopio() {
        this(1, "Punto Eco Norte", "Av. Amazonas y Naciones Unidas",
                "Lunes a Sábado 08:00 - 17:00", "Plástico, Vidrio, Papel", "Activo");
    }

    public LugarDeAcopio(int idDelLugar, String nombreDelCentroDeAcopio, String direccionSector,
                         String horarioDeAtencion, String materialesAceptados, String estado) {
        this.idDelLugar = 1;
        this.nombreDelCentroDeAcopio = "Punto Eco Norte";
        this.direccionSector = "Av. Amazonas y Naciones Unidas";
        this.horarioDeAtencion = "Lunes a Sábado 08:00 - 17:00";
        this.materialesAceptados = "Plástico, Vidrio, Papel";
        this.estado = "Activo";

        setIdDelLugar(idDelLugar);
        setNombreDelCentroDeAcopio(nombreDelCentroDeAcopio);
        setDireccionSector(direccionSector);
        setHorarioDeAtencion(horarioDeAtencion);
        setMaterialesAceptados(materialesAceptados);
        setEstado(estado);
    }

    public int getIdDelLugar() {
        return idDelLugar;
    }

    public String getNombreDelCentroDeAcopio() {
        return nombreDelCentroDeAcopio;
    }

    public String getDireccionSector() {
        return direccionSector;
    }

    public String getHorarioDeAtencion() {
        return horarioDeAtencion;
    }

    public String getMaterialesAceptados() {
        return materialesAceptados;
    }

    public String getEstado() {
        return estado;
    }

    public void setIdDelLugar(int idDelLugar) {
        if (idDelLugar > 0) {
            this.idDelLugar = idDelLugar;
        } else {
            System.out.println("Error: El ID del lugar debe ser mayor a 0.");
        }
    }

    public void setNombreDelCentroDeAcopio(String nombreDelCentroDeAcopio) {
        if (nombreDelCentroDeAcopio != null && !nombreDelCentroDeAcopio.trim().isEmpty()) {
            this.nombreDelCentroDeAcopio = nombreDelCentroDeAcopio;
        } else {
            System.out.println("Error: El nombre del centro de acopio no puede estar vacío.");
        }
    }

    public void setDireccionSector(String direccionSector) {
        if (direccionSector != null && !direccionSector.trim().isEmpty()) {
            this.direccionSector = direccionSector;
        } else {
            System.out.println("Error: La dirección o sector no puede estar vacía.");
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

    public void setEstado(String estado) {
        if (estado != null && !estado.trim().isEmpty()) {
            this.estado = estado;
        } else {
            System.out.println("Error: El estado del lugar de acopio no puede estar vacío.");
        }
    }

    public void activar() {
        this.estado = "Activo";
    }

    public void desactivar() {
        this.estado = "Inactivo";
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
                "\n- Dirección / Sector: " + direccionSector +
                "\n- Horario de Atención: " + horarioDeAtencion +
                "\n- Materiales Aceptados: " + materialesAceptados +
                "\n- Estado: " + estado;
    }
}