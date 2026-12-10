package Dominio;

import java.util.Arrays;
import java.util.Objects;

public class LugarDeAcopio {

    private int idDelLugar;
    private String nombreDelCentroDeAcopio;
    private String direccionSector;
    private String horarioDeAtencion;
    private String materialesAceptados;
    private String estado;
    private ReporteDePuntoCritico[] reportes;

    //sin parametros
    public LugarDeAcopio() {
        this(1, "Punto Eco Norte", "Av. Amazonas y Naciones Unidas",
                "Lunes a Sábado 08:00 - 17:00", "Plástico, Vidrio, Papel", "Disponible",
                new ReporteDePuntoCritico[0]);
    }

    //constructor parametrizado
    public LugarDeAcopio(int idDelLugar, String nombreDelCentroDeAcopio, String direccionSector,
                         String horarioDeAtencion, String materialesAceptados, String estado) {
        this(idDelLugar, nombreDelCentroDeAcopio, direccionSector, horarioDeAtencion,
                materialesAceptados, estado, new ReporteDePuntoCritico[0]);
    }

    public LugarDeAcopio(int idDelLugar, String nombreDelCentroDeAcopio, String direccionSector,
                         String horarioDeAtencion, String materialesAceptados, String estado,
                         ReporteDePuntoCritico[] reportes) {
        this.idDelLugar = 1;
        this.nombreDelCentroDeAcopio = "Punto Eco Norte";
        this.direccionSector = "Av. Amazonas y Naciones Unidas";
        this.horarioDeAtencion = "Lunes a Sábado 08:00 - 17:00";
        this.materialesAceptados = "Plástico, Vidrio, Papel";
        this.estado = "Disponible";
        this.reportes = new ReporteDePuntoCritico[0];

        setIdDelLugar(idDelLugar);
        setNombreDelCentroDeAcopio(nombreDelCentroDeAcopio);
        setDireccionSector(direccionSector);
        setHorarioDeAtencion(horarioDeAtencion);
        setMaterialesAceptados(materialesAceptados);
        setEstado(estado);
        setReportes(reportes);
    }

    public LugarDeAcopio(LugarDeAcopio otro) {
        this(otro != null ? otro.idDelLugar : 1,
                otro != null ? otro.nombreDelCentroDeAcopio : "Punto Eco Norte",
                otro != null ? otro.direccionSector : "Av. Amazonas y Naciones Unidas",
                otro != null ? otro.horarioDeAtencion : "Lunes a Sábado 08:00 - 17:00",
                otro != null ? otro.materialesAceptados : "Plástico, Vidrio, Papel",
                otro != null ? otro.estado : "Disponible",
                otro != null ? Arrays.copyOf(otro.reportes, otro.reportes.length) : new ReporteDePuntoCritico[0]);
    }

    //Get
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

    public ReporteDePuntoCritico[] getReportes() {
        return reportes;
    }

    //Set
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

    public void setReportes(ReporteDePuntoCritico[] reportes) {
        if (reportes != null) {
            this.reportes = reportes;
        } else {
            System.out.println("Error: La lista de reportes no puede ser nula.");
        }
    }

    //Métodos de negocio
    public boolean actualizarLugar(String nombreDelCentroDeAcopio, String direccionSector,
                                   String horarioDeAtencion, String materialesAceptados, String estado) {
        if (nombreDelCentroDeAcopio == null || nombreDelCentroDeAcopio.trim().isEmpty()
                || direccionSector == null || direccionSector.trim().isEmpty()
                || horarioDeAtencion == null || horarioDeAtencion.trim().isEmpty()
                || materialesAceptados == null || materialesAceptados.trim().isEmpty()
                || estado == null || estado.trim().isEmpty()) {
            return false;
        }
        setNombreDelCentroDeAcopio(nombreDelCentroDeAcopio);
        setDireccionSector(direccionSector);
        setHorarioDeAtencion(horarioDeAtencion);
        setMaterialesAceptados(materialesAceptados);
        setEstado(estado);
        return true;
    }

    public boolean actualizarLugar(LugarDeAcopio nuevoLugar) {
        if (nuevoLugar == null) {
            return false;
        }
        return actualizarLugar(nuevoLugar.getNombreDelCentroDeAcopio(), nuevoLugar.getDireccionSector(),
                nuevoLugar.getHorarioDeAtencion(), nuevoLugar.getMaterialesAceptados(), nuevoLugar.getEstado());
    }

    public boolean tieneMismoEstado(String estado) {
        return this.estado != null && estado != null
                && this.estado.equalsIgnoreCase(estado.trim());
    }

    public boolean tieneMismoEstado(LugarDeAcopio otroLugar) {
        if (otroLugar == null) {
            return false;
        }
        return tieneMismoEstado(otroLugar.getEstado());
    }

    //CRUD: Reportes de Puntos Críticos
    public boolean crearReporte(ReporteDePuntoCritico reporte) {
        if (reporte == null || buscarReporte(reporte) != null) {
            return false;
        }
        ReporteDePuntoCritico[] nuevoArreglo = Arrays.copyOf(reportes, reportes.length + 1);
        nuevoArreglo[reportes.length] = reporte;
        this.reportes = nuevoArreglo;
        return true;
    }

    public String consultarReportes() {
        if (reportes.length == 0) {
            return "No existen reportes registrados para este lugar de acopio.";
        }
        StringBuilder sb = new StringBuilder("Reportes del lugar " + nombreDelCentroDeAcopio + ":");
        for (int i = 0; i < reportes.length; i++) {
            sb.append("\n[").append(i).append("] ").append(reportes[i]);
        }
        return sb.toString();
    }

    public ReporteDePuntoCritico buscarReporte(ReporteDePuntoCritico reporte) {
        if (reporte == null) {
            return null;
        }
        for (ReporteDePuntoCritico actual : reportes) {
            if (actual != null && actual.equals(reporte)) {
                return actual;
            }
        }
        return null;
    }

    public ReporteDePuntoCritico buscarReporte(int indice) {
        if (indice < 0 || indice >= reportes.length) {
            return null;
        }
        return reportes[indice];
    }

    public ReporteDePuntoCritico buscarReporte(String descripcionDelProblema) {
        if (descripcionDelProblema == null) {
            return null;
        }
        for (ReporteDePuntoCritico actual : reportes) {
            if (actual != null && actual.getDescripcionDelProblema() != null &&
                    actual.getDescripcionDelProblema().equalsIgnoreCase(descripcionDelProblema.trim())) {
                return actual;
            }
        }
        return null;
    }

    public boolean editarReporte(int indice, ReporteDePuntoCritico nuevoReporte) {
        if (indice < 0 || indice >= reportes.length || nuevoReporte == null) {
            return false;
        }
        for (int i = 0; i < reportes.length; i++) {
            if (i != indice && reportes[i] != null && reportes[i].equals(nuevoReporte)) {
                return false;
            }
        }
        reportes[indice] = nuevoReporte;
        return true;
    }

    public boolean eliminarReporte(int indice) {
        if (indice < 0 || indice >= reportes.length) {
            return false;
        }
        ReporteDePuntoCritico[] nuevoArreglo = new ReporteDePuntoCritico[reportes.length - 1];
        for (int i = 0, j = 0; i < reportes.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = reportes[i];
            }
        }
        this.reportes = nuevoArreglo;
        return true;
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
        return "Datos del Lugar de Acopio: " +
                "\n- ID del Lugar: " + idDelLugar +
                "\n- Nombre del Centro de Acopio: " + nombreDelCentroDeAcopio +
                "\n- Dirección / Sector: " + direccionSector +
                "\n- Horario de Atención: " + horarioDeAtencion +
                "\n- Materiales Aceptados: " + materialesAceptados +
                "\n- Estado: " + estado +
                "\n- Reportes asociados (" + reportes.length + "): " + Arrays.toString(reportes);
    }
}