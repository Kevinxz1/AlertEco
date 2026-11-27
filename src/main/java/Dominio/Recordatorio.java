package Dominio;

import java.time.LocalDateTime;
import java.util.Objects;

public class Recordatorio {

    private int idDeRecordatorio;
    private String tituloActividad;
    private LocalDateTime fechaYHora;
    private String frecuencia;

    //sin parametros
    public Recordatorio() {
        this(1, "Sacar residuos reciclables", LocalDateTime.now(), "Semanal");
    }

    //constructor parametrizado
    public Recordatorio(int idDeRecordatorio, String tituloActividad,
                        LocalDateTime fechaYHora, String frecuencia) {
        this.idDeRecordatorio = 1;
        this.tituloActividad = "Sacar residuos reciclables";
        this.fechaYHora = LocalDateTime.now();
        this.frecuencia = "Semanal";

        setIdDeRecordatorio(idDeRecordatorio);
        setTituloActividad(tituloActividad);
        setFechaYHora(fechaYHora);
        setFrecuencia(frecuencia);
    }

    public Recordatorio(Recordatorio otro) {
        this(otro != null ? otro.idDeRecordatorio : 1,
                otro != null ? otro.tituloActividad : "Sacar residuos reciclables",
                otro != null && otro.fechaYHora != null ? otro.fechaYHora : LocalDateTime.now(),
                otro != null ? otro.frecuencia : "Semanal");
    }

    //Get
    public int getIdDeRecordatorio() {
        return idDeRecordatorio;
    }

    public String getTituloActividad() {
        return tituloActividad;
    }

    public LocalDateTime getFechaYHora() {
        return fechaYHora;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    //Set
    public void setIdDeRecordatorio(int idDeRecordatorio) {
        if (idDeRecordatorio > 0) {
            this.idDeRecordatorio = idDeRecordatorio;
        } else {
            System.out.println("Error: El ID del recordatorio debe ser mayor a 0.");
        }
    }

    public void setTituloActividad(String tituloActividad) {
        if (tituloActividad != null && !tituloActividad.trim().isEmpty()) {
            this.tituloActividad = tituloActividad;
        } else {
            System.out.println("Error: El título de la actividad no puede estar vacío.");
        }
    }

    public void setFechaYHora(LocalDateTime fechaYHora) {
        if (fechaYHora != null && !fechaYHora.isBefore(LocalDateTime.now())) {
            this.fechaYHora = fechaYHora;
        } else {
            System.out.println("Error: La fecha y hora deben ser futuras y no nulas.");
        }
    }

    public void setFrecuencia(String frecuencia) {
        if (frecuencia != null && !frecuencia.trim().isEmpty()) {
            this.frecuencia = frecuencia;
        } else {
            System.out.println("Error: La frecuencia no puede estar vacía.");
        }
    }

    //Métodos de negocio
    public boolean actualizarRecordatorio(String tituloActividad, String frecuencia) {
        if (tituloActividad == null || tituloActividad.trim().isEmpty()
                || frecuencia == null || frecuencia.trim().isEmpty()) {
            return false;
        }
        setTituloActividad(tituloActividad);
        setFrecuencia(frecuencia);
        return true;
    }

    public boolean actualizarRecordatorio(Recordatorio nuevoRecordatorio) {
        if (nuevoRecordatorio == null) {
            return false;
        }
        setTituloActividad(nuevoRecordatorio.getTituloActividad());
        setFechaYHora(nuevoRecordatorio.getFechaYHora());
        setFrecuencia(nuevoRecordatorio.getFrecuencia());
        return true;
    }

    public boolean tieneMismaFrecuencia(String frecuencia) {
        return this.frecuencia != null && frecuencia != null
                && this.frecuencia.equalsIgnoreCase(frecuencia.trim());
    }

    public boolean tieneMismaFrecuencia(Recordatorio otroRecordatorio) {
        if (otroRecordatorio == null) {
            return false;
        }
        return tieneMismaFrecuencia(otroRecordatorio.getFrecuencia());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Recordatorio)) {
            return false;
        }
        Recordatorio otro = (Recordatorio) obj;
        return this.idDeRecordatorio == otro.idDeRecordatorio;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDeRecordatorio);
    }

    @Override
    public String toString() {
        return "Datos del Recordatorio: " +
                "\n- ID Recordatorio: " + idDeRecordatorio +
                "\n- Título Actividad: " + tituloActividad +
                "\n- Fecha y Hora: " + fechaYHora +
                "\n- Frecuencia: " + frecuencia;
    }
}