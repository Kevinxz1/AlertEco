package test;

import Dominio.LugarDeAcopio;

public class TestLugarDeAcopio {

    public void probarLugarDeAcopio() {
        LugarDeAcopio lugar = new LugarDeAcopio(
                1,
                "Centro Norte - Av. América",
                "Av. América y Mañosca",
                "Lunes a Sábado 08:00 - 17:00",
                "Plástico, Vidrio, Papel",
                "Activo"
        );

        System.out.println("TEST LUGAR DE ACOPIO");
        System.out.println("ID del lugar: " + lugar.getIdDelLugar());
        System.out.println("Nombre del centro: " + lugar.getNombreDelCentroDeAcopio());
        System.out.println("Dirección / Sector: " + lugar.getDireccionSector());
        System.out.println("Horario de atención: " + lugar.getHorarioDeAtencion());
        System.out.println("Materiales aceptados: " + lugar.getMaterialesAceptados());
        System.out.println("Estado: " + lugar.getEstado());

        lugar.setEstado("Lleno");
        System.out.println("\nDatos actualizados:\n" + lugar);
        System.out.println("----------------------------");
    }
}