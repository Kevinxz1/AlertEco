package test;

import Dominio.EstadoAcopio;
import Dominio.LugarDeAcopio;
import Dominio.Sector;

public class TestLugarDeAcopio {

    public void probarLugarDeAcopio() {
        LugarDeAcopio lugar = new LugarDeAcopio(
                "Centro Norte - Av. América",
                "Av. América y Mañosca",
                Sector.UNIVERSIDAD_CENTRAL,
                "Lunes a Sábado 08:00 - 17:00",
                "Plástico, Vidrio, Papel",
                EstadoAcopio.DISPONIBLE
        );

        System.out.println("TEST LUGAR DE ACOPIO");
        System.out.println("ID del lugar: " + lugar.getIdDelLugar());
        System.out.println("Nombre del centro: " + lugar.getNombreDelCentroDeAcopio());
        System.out.println("Dirección: " + lugar.getDireccion());
        System.out.println("Sector: " + lugar.getSector());
        System.out.println("Horario de atención: " + lugar.getHorarioDeAtencion());
        System.out.println("Materiales aceptados: " + lugar.getMaterialesAceptados());
        System.out.println("Estado inicial: " + lugar.getEstado());

        lugar.desactivar();
        System.out.println("Estado tras desactivar(): " + lugar.getEstado());

        lugar.activar();
        System.out.println("Estado tras activar(): " + lugar.getEstado());

        System.out.println("\nDatos actuales:\n" + lugar);
        System.out.println("----------------------------");
    }
}