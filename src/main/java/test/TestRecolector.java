package test;

import Dominio.LugarDeAcopio;
import Dominio.Recolector;
import Dominio.ReporteDePuntoCritico;

public class TestRecolector {
    public void probarRecolector() {
        Recolector recolector = new Recolector(
                101,
                "Luis Hamilton",
                "luis@recolector.com",
                "0987654321",
                "Ruta Sur",
                "rec12345",
                "Activo",
                "Zona Sur"
        );

        LugarDeAcopio lugar = new LugarDeAcopio(
                1, "Punto Eco Sur", "Av. Maldonado",
                "08:00 - 17:00", "Plástico, Cartón", "Activo");

        ReporteDePuntoCritico reporte1 = new ReporteDePuntoCritico(
                1, "Av. Maldonado y Morán Valverde", "Contenedor desbordado",
                "foto_sur.jpg", "Abierto", lugar);
        ReporteDePuntoCritico reporteActualizado = new ReporteDePuntoCritico(
                1, "Av. Maldonado y Morán Valverde", "Contenedor vaciado y limpio",
                "foto_sur_resuelto.jpg", "Resuelto", lugar);

        System.out.println("TEST RECOLECTOR");
        System.out.println("ID: " + recolector.getIdUsuario());
        System.out.println("Nombre: " + recolector.getNombresYApellidos());
        System.out.println("Correo: " + recolector.getCorreoElectronico());
        System.out.println("Teléfono: " + recolector.getTelefonoDeContacto());
        System.out.println("Sector/Ruta: " + recolector.getSectorDireccion());
        System.out.println("Zona asignada: " + recolector.getZonaAsignada());
        System.out.println("Estado cuenta: " + recolector.getEstadoDeLaCuenta());
        System.out.println("Credenciales válidas: " + recolector.validarCredenciales("luis@recolector.com", "rec12345"));

        recolector.setZonaAsignada("Zona Centro");
        System.out.println("Nueva zona asignada: " + recolector.getZonaAsignada());

        System.out.println("\n[CRUD REPORTES]");
        System.out.println("Levantar reporte1 (true): " + recolector.levantarReporte(reporte1));
        System.out.println("Levantar duplicado (false): " + recolector.levantarReporte(reporte1));
        System.out.println(recolector.consultarReporte());

        System.out.println("\nActualizar reporte índice 0 (true): " + recolector.actualizarReporte(0, reporteActualizado));
        System.out.println(recolector.consultarReporte());

        System.out.println("\nEliminar reporte índice 0 (true): " + recolector.eliminarReporte(0));
        System.out.println(recolector.consultarReporte());

        System.out.println("\nDetalle completo:\n" + recolector);
        System.out.println("-----------------------");
    }
}