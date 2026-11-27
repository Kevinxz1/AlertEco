package Dominio;

import java.util.Date;
import java.util.Objects;
public class PagoDeReciclaje {

    private int idDePago;
    private double montoDePago;
    private Date fechaDePago;
    private String estadoDePago;

    //constructor sin parametors
    public PagoDeReciclaje(){
        this(1, 0.0, new Date(), "Pendiente");
    }

    //Constructor parametrizado
    public PagoDeReciclaje(int idDePago, double montoDePago, Date fechaDePago) {
        this(idDePago, montoDePago, fechaDePago, "Pendiente");
    }

    public PagoDeReciclaje(int idDePago, double montoDePago, Date fechaDePago, String estadoDePago){
        this.idDePago = 1;
        this.montoDePago = 5.0;
        this.fechaDePago = new Date();
        this.estadoDePago = "Pendiente";

        setIdDePago(idDePago);
        setMontoDePago(montoDePago);
        setFechaDePago(fechaDePago);
        setEstadoDePago(estadoDePago);
    }
    public PagoDeReciclaje(PagoDeReciclaje otro) {
        this(otro != null ? otro.idDePago : 1, otro != null ? otro.montoDePago : 5.0, otro != null && otro.fechaDePago != null ? new Date(otro.fechaDePago.getTime()) : new Date(), otro != null ? otro.estadoDePago : "Pendiente");
    }

    //GETS
    public int getIdDePago(){
        return idDePago;
    }
    public double getMontoDePago(){
        return montoDePago;
    }
    public Date getFechaDePago(){
        return fechaDePago;
    }
    public String getEstadoDePago(){
        return estadoDePago;
    }

    //Setters
    public void setIdDePago(int idDePago){
        if(idDePago>0){
            this.idDePago = idDePago;
        }
        else{
            System.out.println("Error!, El ID del pago tiene que ser mayor que 0");
        }
    }
    public void setMontoDePago(double montoDePago){
        if(montoDePago >0){
            this.montoDePago = montoDePago;
        }
        else{
            System.out.println("Error!, el pago debe ser mayor que cero");
        }
    }
    public void setFechaDePago(Date fechaDePago){
        if(fechaDePago !=null){
            this.fechaDePago = fechaDePago;
        }
        else{
            System.out.println("Error, la fecha no puede estar vacia");
        }
    }
    public void setEstadoDePago(String estadoDePago){
        if(estadoDePago !=null && !estadoDePago.trim().isEmpty()){
            this.estadoDePago = estadoDePago;
        }
        else{
            System.out.println("Error!, El estado de pago no puede estar vacio");
        }
    }

    //Metodos de negocio

    public void generarPago(){
        this.estadoDePago = "Pagado";
        this.fechaDePago = new Date();
    }

    public PagoDeReciclaje consultarPago(){
        return this;
    }

    public double calcularMonto(String tipoDeMaterial, double pesoKg) {
        if (tipoDeMaterial == null || pesoKg <= 0) {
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
        return Math.round(pesoKg * tarifaPorKg * 100.0) / 100.0;
    }

    public boolean generarPago(EntregaDeReciclaje entrega) {
        if (entrega == null) {
            return false;
        }
        double montoCalculado = calcularMonto(entrega.getTipoDeMaterial(), entrega.getPesoOCantidadAproximada());
        if (montoCalculado <= 0) {
            return false;
        }
        setMontoDePago(montoCalculado);
        generarPago();
        return true;
    }

    public boolean actualizaPago(double montoDePago, String estadoDePago){
        if(montoDePago <=0 || estadoDePago == null || estadoDePago.trim().isEmpty()){
            return false;
        }
        setMontoDePago(montoDePago);
        setEstadoDePago(estadoDePago);
        return true;
    }

    public boolean actualizarPago(PagoDeReciclaje nuevoPago){
        if(nuevoPago == null){
            return false;
        }
        setMontoDePago(nuevoPago.getMontoDePago());
        setFechaDePago(nuevoPago.getFechaDePago());
        setEstadoDePago(nuevoPago.getEstadoDePago());
        return true;
    }

    public boolean tieneMismoEstado(String estadoDePago){
        return this.estadoDePago !=null && estadoDePago !=null && this.estadoDePago.equalsIgnoreCase(estadoDePago.trim());
    }

    public boolean tieneMismoEstado(PagoDeReciclaje otroPago){
        if(otroPago == null){
            return false;
        }
        return tieneMismoEstado(otroPago.getEstadoDePago());
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(!(obj instanceof PagoDeReciclaje)){
            return false;
        }
        PagoDeReciclaje otro =(PagoDeReciclaje) obj;
        return this.idDePago == otro.idDePago;
    }
    @Override
    public int hashCode() {
        return Objects.hash(idDePago);
    }

    @Override
    public String toString() {
        return "Datos del Pago de Reciclaje: " +
                "\n- ID Pago: " + idDePago +
                "\n- Monto de Pago: $" + montoDePago +
                "\n- Fecha de Pago: " + fechaDePago +
                "\n- Estado de Pago: " + estadoDePago;
    }




}
