package Dominio;

import java.util.Arrays;
import java.util.Objects;

public class Recolector extends Usuario {

    private String zonaAsignada;
    private ReporteDePuntoCritico[] reportes;

    public Recolector() {
        super();
        this.zonaAsignada = "Centro Norte";
        this.reportes = new ReporteDePuntoCritico[0];
    }

    public Recolector(int idUsuario, String nombresYApellidos, String correoElectronico,
                      String telefonoDeContacto, String sectorDireccion, String contrasena,
                      String estadoDeLaCuenta, String zonaAsignada) {
        super(idUsuario, nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta);
        this.zonaAsignada = "Centro Norte";
        this.reportes = new ReporteDePuntoCritico[0];
        setZonaAsignada(zonaAsignada);
    }

    public String getZonaAsignada() {
        return zonaAsignada;
    }

    public ReporteDePuntoCritico[] getReportes() {
        return reportes;
    }

    public void setZonaAsignada(String zonaAsignada) {
        if (zonaAsignada != null && !zonaAsignada.trim().isEmpty()) {
            this.zonaAsignada = zonaAsignada;
        } else {
            System.out.println("Error: La zona asignada no puede estar vacía.");
        }
    }

    public void setReportes(ReporteDePuntoCritico[] reportes) {
        if (reportes != null) {
            this.reportes = reportes;
        } else {
            System.out.println("Error: La lista de reportes no puede ser nula.");
        }
    }

    // CRUD: Reportes de Puntos Críticos
    public boolean levantarReporte(ReporteDePuntoCritico reporte) {
        if (reporte == null) {
            return false;
        }
        for (ReporteDePuntoCritico actual : reportes) {
            if (actual != null && actual.equals(reporte)) {
                return false;
            }
        }
        ReporteDePuntoCritico[] nuevoArreglo = Arrays.copyOf(reportes, reportes.length + 1);
        nuevoArreglo[reportes.length] = reporte;
        this.reportes = nuevoArreglo;
        return true;
    }

    public String consultarReporte() {
        if (reportes.length == 0) {
            return "No existen reportes levantados por este recolector.";
        }
        StringBuilder sb = new StringBuilder("Reportes levantados por " + getNombresYApellidos() + ":");
        for (int i = 0; i < reportes.length; i++) {
            sb.append("\n[").append(i).append("] ").append(reportes[i]);
        }
        return sb.toString();
    }

    public boolean actualizarReporte(int indice, ReporteDePuntoCritico nuevoReporte) {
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
                "\n- Zona Asignada: " + zonaAsignada +
                "\n- Reportes levantados (" + reportes.length + ")";
    }
}