package test;

import Dominio.PagoDeReciclaje;

public class TestPagoDeReciclaje {

    public void probarPagoDeReciclaje() {
        System.out.println("TEST PAGO DE RECICLAJE");

        PagoDeReciclaje p1 = new PagoDeReciclaje();
        System.out.println("[1] Constructor sin parámetros:\n" + p1);

        PagoDeReciclaje p2 = new PagoDeReciclaje(12.50);
        System.out.println("\n[2] Constructor parametrizado:\n" + p2);

        double montoCalculado = PagoDeReciclaje.calcularMonto("Plástico", 5.0);
        System.out.println("\n[3] Cálculo de monto (5 kg Plástico): $" + montoCalculado);

        System.out.println("[4] equals() mismo objeto (true): " + p2.equals(p2));
        System.out.println("[5] equals() objetos distintos (false): " + p1.equals(p2));

        System.out.println("\n[6] Probando dato inválido en setter:");
        p2.setMontoDePago(-3.5);
        System.out.println("Estado tras rechazar dato inválido:\n" + p2);
        System.out.println("---------------------------------");
    }
}