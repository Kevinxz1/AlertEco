package test;

import Dominio.LugarDeAcopio;
import Dominio.ReporteDePuntoCritico;

public class TestReporteDePuntoCritico {

    public void probarReporte() {
        LugarDeAcopio lugar = new LugarDeAcopio(
                2,
                "Punto Eco Carolina",
                "Parque La Carolina, entrada sur",
                "Lunes a Domingo 08:00 - 18:00",
                "Cartón, Papel, Plástico",
                "Activo"
        );

        ReporteDePuntoCritico reporte = new ReporteDePuntoCritico(
                1,
                "Parque La Carolina, entrada sur",
                "Acumulación de cartón en Parque La Carolina",
                "evidencia_carolina.jpg",
                "Pendiente",
                lugar
        );

        System.out.println("TEST REPORTE DE PUNTO CRÍTICO");
        System.out.println("ID Reporte: " + reporte.getIdDeReporte());
        System.out.println("Sector / Referencia: " + reporte.getSectorReferenciaDeUbicacion());
        System.out.println("Descripción: " + reporte.getDescripcionDelProblema());
        System.out.println("Fotografía evidencia: " + reporte.getFotografiaDeEvidencia());
        System.out.println("Estado: " + reporte.getEstado());
        System.out.println("Lugar asociado: " + reporte.getLugarDeAcopio().getNombreDelCentroDeAcopio());

        reporte.setEstado("Resuelto");
        System.out.println("\nReporte actualizado:\n" + reporte);
        System.out.println("----------------------------------");
    }
}