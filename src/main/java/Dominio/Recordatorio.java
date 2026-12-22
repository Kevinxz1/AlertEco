package Dominio;

import java.time.LocalDateTime;
import java.util.Objects;

public class Recordatorio implements Notificar {

    private static int contadorRecordatorios = 0;

    private final int idDeRecordatorio;
    private String tituloActividad;
    private LocalDateTime fechaYHora;
    private String frecuencia;

    public Recordatorio() {
        this("Sacar residuos reciclables", LocalDateTime.now().plusDays(1), "Semanal");
    }

    public Recordatorio(String tituloActividad, LocalDateTime fechaYHora, String frecuencia) {
        contadorRecordatorios++;
        this.idDeRecordatorio = contadorRecordatorios;
        this.tituloActividad = "Sacar residuos reciclables";
        this.fechaYHora = LocalDateTime.now().plusDays(1);
        this.frecuencia = "Semanal";

        setTituloActividad(tituloActividad);
        setFechaYHora(fechaYHora);
        setFrecuencia(frecuencia);
    }

    public static int getContadorRecordatorios() {
        return contadorRecordatorios;
    }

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

    @Override
    public String notificar() {
        return "Recordatorio [" + idDeRecordatorio + "]: " + tituloActividad +
                " programado para " + fechaYHora + " (" + frecuencia + ").";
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
        return "Datos del Recordatorio:" +
                "\n- ID Recordatorio: " + idDeRecordatorio +
                "\n- Título Actividad: " + tituloActividad +
                "\n- Fecha y Hora: " + fechaYHora +
                "\n- Frecuencia: " + frecuencia;
    }
}