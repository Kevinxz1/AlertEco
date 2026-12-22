package test;

import Dominio.EstadoAcopio;
import Dominio.LugarDeAcopio;
import Dominio.Recolector;
import Dominio.Sector;
import Dominio.Zona;

public class TestRecolector {

    public void probarRecolector() {
        Recolector recolector = new Recolector(
                "Luis Hamilton",
                "luis@recolector.com",
                "0987654321",
                "Ruta Sur",
                "rec12345",
                "Activo",
                Zona.SUR
        );

        LugarDeAcopio lugar = new LugarDeAcopio(
                "Punto Eco Sur", "Av. Maldonado", Sector.OTRO,
                "08:00 - 17:00", "Plástico, Cartón", EstadoAcopio.DISPONIBLE);

        System.out.println("TEST RECOLECTOR");
        System.out.println("ID: " + recolector.getIdUsuario());
        System.out.println("Nombre: " + recolector.getNombresYApellidos());
        System.out.println("Correo: " + recolector.getCorreoElectronico());
        System.out.println("Teléfono: " + recolector.getTelefonoDeContacto());
        System.out.println("Sector/Ruta: " + recolector.getSectorDireccion());
        System.out.println("Zona asignada: " + recolector.getZonaAsignada());
        System.out.println("Estado cuenta: " + recolector.getEstadoDeLaCuenta());
        System.out.println("Credenciales válidas: " + recolector.validarCredenciales("luis@recolector.com", "rec12345"));

        recolector.setZonaAsignada(Zona.CENTRO);
        System.out.println("Nueva zona asignada: " + recolector.getZonaAsignada());

        System.out.println("\n[ACTUALIZAR ESTADO DE LUGAR DE ACOPIO]");
        System.out.println("Actualizar estado a LLENO (true): " +
                recolector.actualizarEstadoAcopio(lugar, EstadoAcopio.LLENO));
        System.out.println("Estado actual del lugar: " + lugar.getEstado());

        System.out.println("\nDetalle completo:\n" + recolector);
        System.out.println("-----------------------");
    }
}