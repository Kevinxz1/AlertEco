package test;

import Dominio.ReporteDePuntoCritico;
import java.util.Date;

public class TestReporteDePuntoCritico {

    public void probarReporte() {
        ReporteDePuntoCritico reporte = new ReporteDePuntoCritico(
                1,
                "Parque La Carolina, entrada sur",
                "Acumulación de cartón en Parque La Carolina",
                "evidencia_carolina.jpg",
                "Pendiente",
                "En revisión",
                new Date()
        );

        System.out.println("TEST REPORTE DE PUNTO CRÍTICO");
        System.out.println("ID Reporte: " + reporte.getIdDeReporte());
        System.out.println("Sector / Referencia: " + reporte.getSectorReferenciaDeUbicacion());
        System.out.println("Descripción: " + reporte.getDescripcionDelProblema());
        System.out.println("Fotografía evidencia: " + reporte.getFotografiaDeEvidencia());
        System.out.println("Estado: " + reporte.getEstado());
        System.out.println("Nota de resolución: " + reporte.getNotaDeResolucion());
        System.out.println("Fecha de cierre: " + reporte.getFechaDeCierre());

        reporte.setEstado("Atendido");
        reporte.setNotaDeResolucion("Residuos retirados correctamente");
        System.out.println("\nReporte actualizado:\n" + reporte);
        System.out.println("----------------------------------");
    }
}