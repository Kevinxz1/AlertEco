package Dominio;

import java.util.Objects;

public class ReporteDePuntoCritico {

    private int idDeReporte;
    private String sectorReferenciaDeUbicacion;
    private String descripcionDelProblema;
    private String fotografiaDeEvidencia;
    private String estado;
    private LugarDeAcopio lugarDeAcopio;

    public ReporteDePuntoCritico() {
        this(1, "Sector Centro Norte, esquina principal", "Acumulación de residuos sólidos",
                "evidencia_01.jpg", "Abierto", new LugarDeAcopio());
    }

    public ReporteDePuntoCritico(int idDeReporte, String sectorReferenciaDeUbicacion,
                                 String descripcionDelProblema, String fotografiaDeEvidencia,
                                 String estado, LugarDeAcopio lugarDeAcopio) {
        this.idDeReporte = 1;
        this.sectorReferenciaDeUbicacion = "Sector Centro Norte, esquina principal";
        this.descripcionDelProblema = "Acumulación de residuos sólidos";
        this.fotografiaDeEvidencia = "evidencia_01.jpg";
        this.estado = "Abierto";
        this.lugarDeAcopio = new LugarDeAcopio();

        setIdDeReporte(idDeReporte);
        setSectorReferenciaDeUbicacion(sectorReferenciaDeUbicacion);
        setDescripcionDelProblema(descripcionDelProblema);
        setFotografiaDeEvidencia(fotografiaDeEvidencia);
        setEstado(estado);
        setLugarDeAcopio(lugarDeAcopio);
    }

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

    public LugarDeAcopio getLugarDeAcopio() {
        return lugarDeAcopio;
    }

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

    public void setLugarDeAcopio(LugarDeAcopio lugarDeAcopio) {
        if (lugarDeAcopio != null) {
            this.lugarDeAcopio = lugarDeAcopio;
        } else {
            System.out.println("Error: El lugar de acopio asociado no puede ser nulo.");
        }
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
        return "Datos del Reporte de Punto Crítico:" +
                "\n- ID de Reporte: " + idDeReporte +
                "\n- Sector / Referencia de Ubicación: " + sectorReferenciaDeUbicacion +
                "\n- Descripción del Problema: " + descripcionDelProblema +
                "\n- Fotografía de Evidencia: " + fotografiaDeEvidencia +
                "\n- Estado: " + estado +
                "\n- Lugar de Acopio: " + lugarDeAcopio.getNombreDelCentroDeAcopio() +
                " (" + lugarDeAcopio.getEstado() + ")";
    }
}