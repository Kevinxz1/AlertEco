package Dominio;

import java.util.Arrays;
import java.util.Objects;

public class UsuarioDelHogar extends Usuario {

    private Recordatorio[] recordatorios;

    //sin parametros
    public UsuarioDelHogar() {
        this(new Recordatorio[0]);
    }

    //constructor parametrizado
    public UsuarioDelHogar(Recordatorio[] recordatorios) {
        super();
        this.recordatorios = new Recordatorio[0];
        setRecordatorios(recordatorios);
    }

    public UsuarioDelHogar(int idUsuario, String nombresYApellidos, String correoElectronico,
                           String telefonoDeContacto, String sectorDireccion, String contrasena,
                           String estadoDeLaCuenta) {
        this(idUsuario, nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta, new Recordatorio[0]);
    }

    public UsuarioDelHogar(int idUsuario, String nombresYApellidos, String correoElectronico,
                           String telefonoDeContacto, String sectorDireccion, String contrasena,
                           String estadoDeLaCuenta, Recordatorio[] recordatorios) {
        super(idUsuario, nombresYApellidos, correoElectronico, telefonoDeContacto,
                sectorDireccion, contrasena, estadoDeLaCuenta);
        this.recordatorios = new Recordatorio[0];
        setRecordatorios(recordatorios);
    }

    //Constructor copia
    public UsuarioDelHogar(UsuarioDelHogar otro) {
        this(otro != null ? otro.getIdUsuario() : 1,
                otro != null ? otro.getNombresYApellidos() : "Kevin Galeas",
                otro != null ? otro.getCorreoElectronico() : "kevin@gmail.com",
                otro != null ? otro.getTelefonoDeContacto() : "0999999999",
                otro != null ? otro.getSectorDireccion() : "Centro Norte",
                otro != null ? otro.getContrasena() : "12345678",
                otro != null ? otro.getEstadoDeLaCuenta() : "Activo",
                otro != null ? Arrays.copyOf(otro.recordatorios, otro.recordatorios.length) : new Recordatorio[0]);
    }

    //Get
    public Recordatorio[] getRecordatorios() {
        return recordatorios;
    }

    //Set
    public void setRecordatorios(Recordatorio[] recordatorios) {
        if (recordatorios != null) {
            this.recordatorios = recordatorios;
        } else {
            System.out.println("Error: Los recordatorios no pueden ser nulos.");
        }
    }

    //Métodos de negocio
    // --- CRUD: Recordatorios ---
    public boolean crearRecordatorio(Recordatorio recordatorio) {
        if (recordatorio == null || buscarRecordatorio(recordatorio) != null) {
            return false;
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

    public Recordatorio buscarRecordatorio(Recordatorio recordatorio) {
        if (recordatorio == null) {
            return null;
        }
        for (Recordatorio actual : recordatorios) {
            if (actual != null && actual.equals(recordatorio)) {
                return actual;
            }
        }
        return null;
    }

    public Recordatorio buscarRecordatorio(int indice) {
        if (indice < 0 || indice >= recordatorios.length) {
            return null;
        }
        return recordatorios[indice];
    }

    public Recordatorio buscarRecordatorio(String tituloActividad) {
        if (tituloActividad == null) {
            return null;
        }
        for (Recordatorio actual : recordatorios) {
            if (actual != null && actual.getTituloActividad() != null &&
                    actual.getTituloActividad().equalsIgnoreCase(tituloActividad.trim())) {
                return actual;
            }
        }
        return null;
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

    public boolean editarRecordatorio(Recordatorio actual, Recordatorio nuevoRecordatorio) {
        if (actual == null || nuevoRecordatorio == null) {
            return false;
        }
        for (int i = 0; i < recordatorios.length; i++) {
            if (recordatorios[i] != null && recordatorios[i].equals(actual)) {
                return editarRecordatorio(i, nuevoRecordatorio);
            }
        }
        return false;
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
                "\n- Rol: Usuario del Hogar" +
                "\n- Recordatorios (" + recordatorios.length + "): " + Arrays.toString(recordatorios);
    }
}