package Dominio;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Objects;

public class UsuarioDelHogar extends Usuario {

    private Recordatorio[] recordatorios;

    public UsuarioDelHogar() {
        super();
        this.recordatorios = new Recordatorio[0];
    }

    public UsuarioDelHogar(String nombresYApellidos, String correoElectronico,
                           String telefonoDeContacto, String sectorDireccion, String contrasena,
                           String estadoDeLaCuenta) {
        super(nombresYApellidos, correoElectronico, telefonoDeContacto,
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

    @Override
    public String obtenerRol() {
        return "Usuario del Hogar";
    }

    public void inicializar() {
        if (recordatorios.length > 0) {
            return;
        }
        crearRecordatorio("Sacar botellas PET", LocalDateTime.now().plusDays(1), "Semanal");
        crearRecordatorio("Entregar cartón doblado", LocalDateTime.now().plusDays(3), "Quincenal");
        crearRecordatorio("Separar frascos de vidrio", LocalDateTime.now().plusDays(5), "Semanal");
        crearRecordatorio("Llevar papel de cuadernos", LocalDateTime.now().plusDays(7), "Mensual");
        crearRecordatorio("Revisar compost orgánico", LocalDateTime.now().plusDays(10), "Semanal");
    }

    public boolean validarDuplicado(Object o) {
        if (o instanceof Recordatorio) {
            Recordatorio nuevo = (Recordatorio) o;
            for (Recordatorio actual : recordatorios) {
                if (actual != null && actual.equals(nuevo)) {
                    return true;
                }
            }
        }
        return false;
    }

    // CRUD: Recordatorios (parámetro referencia)
    public boolean crearRecordatorio(Recordatorio recordatorio) {
        if (recordatorio == null || validarDuplicado(recordatorio)) {
            return false;
        }
        Recordatorio[] nuevoArreglo = Arrays.copyOf(recordatorios, recordatorios.length + 1);
        nuevoArreglo[recordatorios.length] = recordatorio;
        this.recordatorios = nuevoArreglo;
        return true;
    }

    // Sobrecarga CRUD: Recordatorios (parámetros individuales)
    public boolean crearRecordatorio(String tituloActividad, LocalDateTime fechaYHora, String frecuencia) {
        Recordatorio nuevo = new Recordatorio(tituloActividad, fechaYHora, frecuencia);
        return crearRecordatorio(nuevo);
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

    // Sobrecarga CRUD: Eliminar por referencia
    public boolean eliminarRecordatorio(Recordatorio recordatorio) {
        if (recordatorio == null) {
            return false;
        }
        for (int i = 0; i < recordatorios.length; i++) {
            if (recordatorios[i] != null && recordatorios[i].equals(recordatorio)) {
                return eliminarRecordatorio(i);
            }
        }
        return false;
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
                "\n- Recordatorios (" + recordatorios.length + ")";
    }
}