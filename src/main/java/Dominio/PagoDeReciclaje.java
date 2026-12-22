package Dominio;

import java.util.Objects;

public class PagoDeReciclaje {

    private static int contadorPagos = 0;

    private final int idDePago;
    private double montoDePago;

    public PagoDeReciclaje() {
        this(1.0);
    }

    public PagoDeReciclaje(double montoDePago) {
        contadorPagos++;
        this.idDePago = contadorPagos;
        this.montoDePago = 1.0;

        setMontoDePago(montoDePago);
    }

    public static int getContadorPagos() {
        return contadorPagos;
    }

    public int getIdDePago() {
        return idDePago;
    }

    public double getMontoDePago() {
        return montoDePago;
    }

    public void setMontoDePago(double montoDePago) {
        if (montoDePago > 0) {
            this.montoDePago = montoDePago;
        } else {
            System.out.println("Error: El monto de pago debe ser mayor a 0.");
        }
    }

    public static double calcularMonto(String tipoDeMaterial, double pesoEnKg) {
        if (tipoDeMaterial == null || pesoEnKg <= 0) {
            return 0.0;
        }
        double tarifaPorKg;
        switch (tipoDeMaterial.trim().toLowerCase()) {
            case "plástico":
            case "plastico":
                tarifaPorKg = 0.50;
                break;
            case "vidrio":
                tarifaPorKg = 0.30;
                break;
            case "papel":
            case "cartón":
            case "carton":
                tarifaPorKg = 0.25;
                break;
            default:
                tarifaPorKg = 0.20;
                break;
        }
        return Math.max(0.01, Math.round(pesoEnKg * tarifaPorKg * 100.0) / 100.0);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PagoDeReciclaje)) {
            return false;
        }
        PagoDeReciclaje otro = (PagoDeReciclaje) obj;
        return this.idDePago == otro.idDePago;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDePago);
    }

    @Override
    public String toString() {
        return "Datos del Pago de Reciclaje:" +
                "\n- ID Pago: " + idDePago +
                "\n- Monto de Pago: $" + montoDePago;
    }
}