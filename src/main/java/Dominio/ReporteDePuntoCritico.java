package Dominio;

import java.util.Date;
import java.util.Objects;

public class ReporteDePuntoCritico {

    private int idDeReporte;
    private String sectorReferenciaDeUbicacion;
    private String descripcionDelProblema;
    private String fotografiaDeEvidencia;
    private String estado;
    private String notaDeResolucion;
    private Date fechaDeCierre;

    //sin parametros
    public ReporteDePuntoCritico() {
        this(1, "Sector Centro Norte, esquina principal", "Acumulación de residuos sólidos",
                "evidencia_01.jpg", "Pendiente", "Sin resolución", new Date());
    }

    //constructor parametrizado
    public ReporteDePuntoCritico(int idDeReporte, String sectorReferenciaDeUbicacion,
                                 String descripcionDelProblema, String fotografiaDeEvidencia) {
        this(idDeReporte, sectorReferenciaDeUbicacion, descripcionDelProblema,
                fotografiaDeEvidencia, "Pendiente", "Sin resolución", new Date());
    }

    public ReporteDePuntoCritico(int idDeReporte, String sectorReferenciaDeUbicacion,
                                 String descripcionDelProblema, String fotografiaDeEvidencia,
                                 String estado, String notaDeResolucion, Date fechaDeCierre) {
        this.idDeReporte = 1;
        this.sectorReferenciaDeUbicacion = "Sector Centro Norte, esquina principal";
        this.descripcionDelProblema = "Acumulación de residuos sólidos";
        this.fotografiaDeEvidencia = "evidencia_01.jpg";
        this.estado = "Pendiente";
        this.notaDeResolucion = "Sin resolución";
        this.fechaDeCierre = new Date();

        setIdDeReporte(idDeReporte);
        setSectorReferenciaDeUbicacion(sectorReferenciaDeUbicacion);
        setDescripcionDelProblema(descripcionDelProblema);
        setFotografiaDeEvidencia(fotografiaDeEvidencia);
        setEstado(estado);
        setNotaDeResolucion(notaDeResolucion);
        setFechaDeCierre(fechaDeCierre);
    }

    public ReporteDePuntoCritico(ReporteDePuntoCritico otro) {
        this(otro != null ? otro.idDeReporte : 1,
                otro != null ? otro.sectorReferenciaDeUbicacion : "Sector Centro Norte, esquina principal",
                otro != null ? otro.descripcionDelProblema : "Acumulación de residuos sólidos",
                otro != null ? otro.fotografiaDeEvidencia : "evidencia_01.jpg",
                otro != null ? otro.estado : "Pendiente",
                otro != null ? otro.notaDeResolucion : "Sin resolución",
                otro != null && otro.fechaDeCierre != null ? new Date(otro.fechaDeCierre.getTime()) : new Date());
    }

    //Get
    public int getIdDeReporte() {
        return idDeReporte;
    }

    public String getSectorReferenciaDeUbicacion() {
        return sectorReferenciaDeUbicacion;
    }

    public String getDescripcionDelProblema() {
        return descripcionDelProblema;
    }

    public String getFotografiaDeEvidencia() {
        return fotografiaDeEvidencia;
    }

    public String getEstado() {
        return estado;
    }

    public String getNotaDeResolucion() {
        return notaDeResolucion;
    }

    public Date getFechaDeCierre() {
        return fechaDeCierre;
    }

    //Set
    public void setIdDeReporte(int idDeReporte) {
        if (idDeReporte > 0) {
            this.idDeReporte = idDeReporte;
        } else {
            System.out.println("Error: El ID del reporte debe ser mayor a 0.");
        }
    }

    public void setSectorReferenciaDeUbicacion(String sectorReferenciaDeUbicacion) {
        if (sectorReferenciaDeUbicacion != null && !sectorReferenciaDeUbicacion.trim().isEmpty()) {
            this.sectorReferenciaDeUbicacion = sectorReferenciaDeUbicacion;
        } else {
            System.out.println("Error: El sector de referencia no puede estar vacío.");
        }
    }

    public void setDescripcionDelProblema(String descripcionDelProblema) {
        if (descripcionDelProblema != null && !descripcionDelProblema.trim().isEmpty()) {
            this.descripcionDelProblema = descripcionDelProblema;
        } else {
            System.out.println("Error: La descripción del problema no puede estar vacía.");
        }
    }

    public void setFotografiaDeEvidencia(String fotografiaDeEvidencia) {
        if (fotografiaDeEvidencia != null && !fotografiaDeEvidencia.trim().isEmpty()) {
            this.fotografiaDeEvidencia = fotografiaDeEvidencia;
        } else {
            System.out.println("Error: La fotografía de evidencia no puede estar vacía.");
        }
    }

    public void setEstado(String estado) {
        if (estado != null && !estado.trim().isEmpty()) {
            this.estado = estado;
        } else {
            System.out.println("Error: El estado del reporte no puede estar vacío.");
        }
    }

    public void setNotaDeResolucion(String notaDeResolucion) {
        if (notaDeResolucion != null && !notaDeResolucion.trim().isEmpty()) {
            this.notaDeResolucion = notaDeResolucion;
        } else {
            System.out.println("Error: La nota de resolución no puede estar vacía.");
        }
    }

    public void setFechaDeCierre(Date fechaDeCierre) {
        if (fechaDeCierre != null) {
            this.fechaDeCierre = fechaDeCierre;
        } else {
            System.out.println("Error: La fecha de cierre no puede ser nula.");
        }
    }

    //Métodos de negocio
    public boolean actualizarReporte(String descripcionDelProblema, String estado, String notaDeResolucion) {
        if (descripcionDelProblema == null || descripcionDelProblema.trim().isEmpty()
                || estado == null || estado.trim().isEmpty()
                || notaDeResolucion == null || notaDeResolucion.trim().isEmpty()) {
            return false;
        }
        setDescripcionDelProblema(descripcionDelProblema);
        setEstado(estado);
        setNotaDeResolucion(notaDeResolucion);
        return true;
    }

    public boolean actualizarReporte(ReporteDePuntoCritico nuevoReporte) {
        if (nuevoReporte == null) {
            return false;
        }
        setSectorReferenciaDeUbicacion(nuevoReporte.getSectorReferenciaDeUbicacion());
        setDescripcionDelProblema(nuevoReporte.getDescripcionDelProblema());
        setFotografiaDeEvidencia(nuevoReporte.getFotografiaDeEvidencia());
        setEstado(nuevoReporte.getEstado());
        setNotaDeResolucion(nuevoReporte.getNotaDeResolucion());
        setFechaDeCierre(nuevoReporte.getFechaDeCierre());
        return true;
    }

    public boolean tieneMismoEstado(String estado) {
        return this.estado != null && estado != null
                && this.estado.equalsIgnoreCase(estado.trim());
    }

    public boolean tieneMismoEstado(ReporteDePuntoCritico otroReporte) {
        if (otroReporte == null) {
            return false;
        }
        return tieneMismoEstado(otroReporte.getEstado());
    }

    public boolean cerrarReporte(String notaDeResolucion) {
        if ("Resuelto".equalsIgnoreCase(this.estado)) {
            System.out.println("Aviso: El reporte ya fue atendido previamente.");
            return false;
        }
        this.estado = "Resuelto";
        if (notaDeResolucion != null && !notaDeResolucion.trim().isEmpty()) {
            this.notaDeResolucion = notaDeResolucion;
        }
        this.fechaDeCierre = new Date();
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReporteDePuntoCritico)) {
            return false;
        }
        ReporteDePuntoCritico otro = (ReporteDePuntoCritico) obj;
        return this.idDeReporte == otro.idDeReporte;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDeReporte);
    }

    @Override
    public String toString() {
        return "Datos del Reporte de Punto Crítico: " +
                "\n- ID de Reporte: " + idDeReporte +
                "\n- Sector / Referencia de Ubicación: " + sectorReferenciaDeUbicacion +
                "\n- Descripción del Problema: " + descripcionDelProblema +
                "\n- Fotografía de Evidencia: " + fotografiaDeEvidencia +
                "\n- Estado: " + estado +
                "\n- Nota de Resolución: " + notaDeResolucion +
                "\n- Fecha de Cierre: " + fechaDeCierre;
    }
}