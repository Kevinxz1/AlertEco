package test;

import Dominio.PagoDeReciclaje;

public class TestPagoDeReciclaje {

    public void probarPagoDeReciclaje() {
        System.out.println("TEST PAGO DE RECICLAJE");

        PagoDeReciclaje p1 = new PagoDeReciclaje();
        System.out.println("[1] Constructor sin parámetros:\n" + p1);

        PagoDeReciclaje p2 = new PagoDeReciclaje(2, 12.50);
        System.out.println("\n[2] Constructor parametrizado:\n" + p2);

        double montoCalculado = PagoDeReciclaje.calcularMonto("Plástico", 5.0);
        System.out.println("\n[3] Cálculo de monto (5 kg Plástico): $" + montoCalculado);

        PagoDeReciclaje pMismoId = new PagoDeReciclaje(2, 8.00);
        System.out.println("[4] equals() por mismo ID (true): " + p2.equals(pMismoId));

        System.out.println("\n[5] Probando datos inválidos en setters:");
        p2.setIdDePago(0);
        p2.setMontoDePago(-3.5);
        System.out.println("Estado tras rechazar datos inválidos:\n" + p2);
        System.out.println("---------------------------------");
    }
}