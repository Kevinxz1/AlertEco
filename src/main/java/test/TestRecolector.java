package test;

import Dominio.Recolector;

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

        System.out.println("\nDetalle completo:\n" + recolector);
        System.out.println("-----------------------");
    }
}