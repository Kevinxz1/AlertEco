package test;

import Dominio.PagoDeReciclaje;
import java.util.Date;

public class TestPagoDeReciclaje {

    public void probarPagoDeReciclaje() {
        System.out.println("TEST PAGO DE RECICLAJE");

        PagoDeReciclaje p1 = new PagoDeReciclaje();
        System.out.println("[1] Constructor sin parámetros:\n" + p1);

        PagoDeReciclaje p2 = new PagoDeReciclaje(2, 12.50, new Date(), "Pendiente");
        System.out.println("[2] Constructor parametrizado:\n" + p2);

        p2.generarPago();
        System.out.println("[3] Después de generarPago() + consultarPago():\n" + p2.consultarPago());

        PagoDeReciclaje pCopia = new PagoDeReciclaje(p2);
        System.out.println("[4] Constructor copia y equals(): " + p2.equals(pCopia));

        System.out.println("[5] Probando datos inválidos en setters:");
        p2.setIdDePago(0);
        p2.setMontoDePago(-3.5);
        p2.setFechaDePago(null);
        p2.setEstadoDePago("");
        System.out.println("Actualizar con referencia null: " + p2.actualizarPago((PagoDeReciclaje) null));
    }
}