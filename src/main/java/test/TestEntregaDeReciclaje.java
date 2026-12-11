package test;

import Dominio.EntregaDeReciclaje;
import Dominio.LugarDeAcopio;
import java.util.Date;

public class TestEntregaDeReciclaje {
    public void probarEntrega() {
        LugarDeAcopio lugar = new LugarDeAcopio(
                1,
                "Punto Eco Norte",
                "Av. Amazonas y Naciones Unidas",
                "Lunes a Sábado 08:00 - 17:00",
                "Plástico, Vidrio, Papel",
                "Activo"
        );

        EntregaDeReciclaje entrega = new EntregaDeReciclaje(
                1,
                "Vidrio",
                15.5,
                new Date(),
                "Botellas limpias y separadas",
                lugar
        );

        System.out.println("TEST ENTREGA DE RECICLAJE");
        System.out.println("ID: " + entrega.getIdEntrega());
        System.out.println("Material: " + entrega.getTipoDeMaterial());
        System.out.println("Peso (kg): " + entrega.getPesoEnKg());
        System.out.println("Fecha: " + entrega.getFechaDeEntrega());
        System.out.println("Observaciones: " + entrega.getObservaciones());
        System.out.println("Lugar de acopio: " + entrega.getLugarDeAcopio().getNombreDelCentroDeAcopio());
        System.out.println("Pago generado automáticamente:\n" + entrega.consultarPago());

        // Al actualizar peso o material se recalcula el pago compuesto
        entrega.setTipoDeMaterial("Plástico");
        entrega.setPesoEnKg(10.0);
        System.out.println("\nEntrega actualizada (pago recalculado):\n" + entrega);
        System.out.println("---------------------------------");
    }
}