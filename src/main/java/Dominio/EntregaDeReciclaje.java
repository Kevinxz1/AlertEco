package Dominio;

import java.util.Date;
import java.util.Objects;

public class EntregaDeReciclaje {

    private int idEntrega;
    private String tipoDeMaterial;
    private double pesoEnKg;
    private Date fechaDeEntrega;
    private String observaciones;
    private LugarDeAcopio lugarDeAcopio;
    private PagoDeReciclaje pagoDeReciclaje;

    public EntregaDeReciclaje() {
        this(1, "Plástico", 1.5, new Date(), "Sin observaciones", new LugarDeAcopio());
    }

    public EntregaDeReciclaje(int idEntrega, String tipoDeMaterial, double pesoEnKg,
                              Date fechaDeEntrega, String observaciones, LugarDeAcopio lugarDeAcopio) {
        this.idEntrega = 1;
        this.tipoDeMaterial = "Plástico";
        this.pesoEnKg = 1.5;
        this.fechaDeEntrega = new Date();
        this.observaciones = "Sin observaciones";
        this.lugarDeAcopio = new LugarDeAcopio();

        setIdEntrega(idEntrega);
        setTipoDeMaterial(tipoDeMaterial);
        setPesoEnKg(pesoEnKg);
        setFechaDeEntrega(fechaDeEntrega);
        setObservaciones(observaciones);
        setLugarDeAcopio(lugarDeAcopio);

        // Composición 1 a 1: la entrega genera su propio pago al crearse
        double monto = PagoDeReciclaje.calcularMonto(this.tipoDeMaterial, this.pesoEnKg);
        this.pagoDeReciclaje = new PagoDeReciclaje(this.idEntrega, monto);
    }

    public int getIdEntrega() {
        return idEntrega;
    }

    public String getTipoDeMaterial() {
        return tipoDeMaterial;
    }

    public double getPesoEnKg() {
        return pesoEnKg;
    }

    public Date getFechaDeEntrega() {
        return fechaDeEntrega;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public LugarDeAcopio getLugarDeAcopio() {
        return lugarDeAcopio;
    }

    public PagoDeReciclaje consultarPago() {
        return pagoDeReciclaje;
    }

    public void setIdEntrega(int idEntrega) {
        if (idEntrega > 0) {
            this.idEntrega = idEntrega;
            if (this.pagoDeReciclaje != null) {
                this.pagoDeReciclaje.setIdDePago(idEntrega);
            }
        } else {
            System.out.println("Error: El ID de la entrega debe ser mayor a 0.");
        }
    }

    public void setTipoDeMaterial(String tipoDeMaterial) {
        if (tipoDeMaterial != null && !tipoDeMaterial.trim().isEmpty()) {
            this.tipoDeMaterial = tipoDeMaterial;
            actualizarMontoDePago();
        } else {
            System.out.println("Error: El tipo de material no puede estar vacío.");
        }
    }

    public void setPesoEnKg(double pesoEnKg) {
        if (pesoEnKg > 0) {
            this.pesoEnKg = pesoEnKg;
            actualizarMontoDePago();
        } else {
            System.out.println("Error: El peso en kg debe ser mayor a 0.");
        }
    }

    public void setFechaDeEntrega(Date fechaDeEntrega) {
        if (fechaDeEntrega != null) {
            this.fechaDeEntrega = fechaDeEntrega;
        } else {
            System.out.println("Error: La fecha de entrega no puede ser nula.");
        }
    }

    public void setObservaciones(String observaciones) {
        if (observaciones != null && !observaciones.trim().isEmpty()) {
            this.observaciones = observaciones;
        } else {
            System.out.println("Error: Las observaciones no pueden estar vacías.");
        }
    }

    public void setLugarDeAcopio(LugarDeAcopio lugarDeAcopio) {
        if (lugarDeAcopio != null) {
            this.lugarDeAcopio = lugarDeAcopio;
        } else {
            System.out.println("Error: El lugar de acopio asociado no puede ser nulo.");
        }
    }

    private void actualizarMontoDePago() {
        if (this.pagoDeReciclaje != null) {
            this.pagoDeReciclaje.setMontoDePago(PagoDeReciclaje.calcularMonto(this.tipoDeMaterial, this.pesoEnKg));
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntregaDeReciclaje)) {
            return false;
        }
        EntregaDeReciclaje otra = (EntregaDeReciclaje) obj;
        return this.idEntrega == otra.idEntrega;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEntrega);
    }

    @Override
    public String toString() {
        return "Datos de la Entrega de Reciclaje:" +
                "\n- ID Entrega: " + idEntrega +
                "\n- Tipo de Material: " + tipoDeMaterial +
                "\n- Peso (kg): " + pesoEnKg +
                "\n- Fecha de Entrega: " + fechaDeEntrega +
                "\n- Observaciones: " + observaciones +
                "\n- Lugar de Acopio: " + lugarDeAcopio.getNombreDelCentroDeAcopio() +
                " (" + lugarDeAcopio.getDireccionSector() + ")" +
                "\n- Pago Asociado: $" + pagoDeReciclaje.getMontoDePago();
    }
}