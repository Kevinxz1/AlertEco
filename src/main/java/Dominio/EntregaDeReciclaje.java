package Dominio;

import java.util.Date;
import java.util.Objects;

public class EntregaDeReciclaje {

    private static int contadorEntregas = 0;

    private final int idEntrega;
    private String tipoDeMaterial;
    private double pesoEnKg;
    private Date fechaDeEntrega;
    private String observaciones;
    private UsuarioDelHogar cliente;
    private LugarDeAcopio lugar;
    private PagoDeReciclaje pagoDeReciclaje;

    public EntregaDeReciclaje() {
        this("Plástico", 1.5, new Date(), "Sin observaciones",
                new UsuarioDelHogar(), new LugarDeAcopio());
    }

    public EntregaDeReciclaje(String tipoDeMaterial, double pesoEnKg,
                              Date fechaDeEntrega, String observaciones,
                              UsuarioDelHogar cliente, LugarDeAcopio lugar) {
        contadorEntregas++;
        this.idEntrega = contadorEntregas;
        this.tipoDeMaterial = "Plástico";
        this.pesoEnKg = 1.5;
        this.fechaDeEntrega = new Date();
        this.observaciones = "Sin observaciones";
        this.cliente = new UsuarioDelHogar();
        this.lugar = new LugarDeAcopio();

        setTipoDeMaterial(tipoDeMaterial);
        setPesoEnKg(pesoEnKg);
        setFechaDeEntrega(fechaDeEntrega);
        setObservaciones(observaciones);
        setCliente(cliente);
        setLugar(lugar);

        double monto = PagoDeReciclaje.calcularMonto(this.tipoDeMaterial, this.pesoEnKg);
        this.pagoDeReciclaje = new PagoDeReciclaje(monto);
    }

    public static int getContadorEntregas() {
        return contadorEntregas;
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

    public UsuarioDelHogar getCliente() {
        return cliente;
    }

    public LugarDeAcopio getLugar() {
        return lugar;
    }

    public PagoDeReciclaje consultarPago() {
        return pagoDeReciclaje;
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

    public void setCliente(UsuarioDelHogar cliente) {
        if (cliente != null) {
            this.cliente = cliente;
        } else {
            System.out.println("Error: El cliente asociado no puede ser nulo.");
        }
    }

    public void setLugar(LugarDeAcopio lugar) {
        if (lugar != null) {
            this.lugar = lugar;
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
                "\n- Cliente: " + cliente.getNombresYApellidos() +
                "\n- Lugar de Acopio: " + lugar.getNombreDelCentroDeAcopio() +
                " (" + lugar.getSector() + ")" +
                "\n- Pago Asociado: $" + pagoDeReciclaje.getMontoDePago();
    }
}