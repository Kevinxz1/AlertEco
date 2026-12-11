package Dominio;

import java.util.Arrays;
import java.util.Objects;

public class UsuarioDelHogar extends Usuario {

    private Recordatorio[] recordatorios;

    public UsuarioDelHogar() {
        super();
        this.recordatorios = new Recordatorio[0];
    }

    public UsuarioDelHogar(int idUsuario, String nombresYApellidos, String correoElectronico,
                           String telefonoDeContacto, String sectorDireccion, String contrasena,
                           String estadoDeLaCuenta) {
        super(idUsuario, nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta);
        this.recordatorios = new Recordatorio[0];
    }

    public Recordatorio[] getRecordatorios() {
        return recordatorios;
    }

    public void setRecordatorios(Recordatorio[] recordatorios) {
        if (recordatorios != null) {
            this.recordatorios = recordatorios;
        } else {
            System.out.println("Error: Los recordatorios no pueden ser nulos.");
        }
    }

    // CRUD: Recordatorios (composición)
    public boolean crearRecordatorio(Recordatorio recordatorio) {
        if (recordatorio == null) {
            return false;
        }
        for (Recordatorio actual : recordatorios) {
            if (actual != null && actual.equals(recordatorio)) {
                return false;
            }
        }
        Recordatorio[] nuevoArreglo = Arrays.copyOf(recordatorios, recordatorios.length + 1);
        nuevoArreglo[recordatorios.length] = recordatorio;
        this.recordatorios = nuevoArreglo;
        return true;
    }

    public String consultarRecordatorios() {
        if (recordatorios.length == 0) {
            return "No existen recordatorios registrados.";
        }
        StringBuilder sb = new StringBuilder("Recordatorios:");
        for (int i = 0; i < recordatorios.length; i++) {
            sb.append("\n[").append(i).append("] ").append(recordatorios[i]);
        }
        return sb.toString();
    }

    public boolean editarRecordatorio(int indice, Recordatorio nuevoRecordatorio) {
        if (indice < 0 || indice >= recordatorios.length || nuevoRecordatorio == null) {
            return false;
        }
        for (int i = 0; i < recordatorios.length; i++) {
            if (i != indice && recordatorios[i] != null && recordatorios[i].equals(nuevoRecordatorio)) {
                return false;
            }
        }
        recordatorios[indice] = nuevoRecordatorio;
        return true;
    }

    public boolean eliminarRecordatorio(int indice) {
        if (indice < 0 || indice >= recordatorios.length) {
            return false;
        }
        Recordatorio[] nuevoArreglo = new Recordatorio[recordatorios.length - 1];
        for (int i = 0, j = 0; i < recordatorios.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = recordatorios[i];
            }
        }
        this.recordatorios = nuevoArreglo;
        return true;
    }

    // Dependencia: visualiza reportes críticos para evaluar si conviene acudir
    public String visualizarReportes(ReporteDePuntoCritico[] reportes) {
        if (reportes == null || reportes.length == 0) {
            return "No existen reportes de puntos críticos registrados.";
        }
        StringBuilder sb = new StringBuilder("Reportes de puntos críticos activos:");
        int activos = 0;
        for (int i = 0; i < reportes.length; i++) {
            ReporteDePuntoCritico reporte = reportes[i];
            if (reporte != null && !"Resuelto".equalsIgnoreCase(reporte.getEstado())) {
                sb.append("\n[").append(activos).append("] ").append(reporte);
                activos++;
            }
        }
        if (activos == 0) {
            return "No hay alertas activas; todos los puntos críticos han sido resueltos.";
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UsuarioDelHogar)) {
            return false;
        }
        UsuarioDelHogar otro = (UsuarioDelHogar) obj;
        return super.equals(otro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), UsuarioDelHogar.class);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\n- Rol: Usuario del Hogar" +
                "\n- Recordatorios (" + recordatorios.length + ")";
    }
}