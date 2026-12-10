package test;

import Dominio.*;
import java.util.Date;

public class TestGestorReciclaje {

    public void probarGestorReciclaje() {
        GestorReciclaje gestor = new GestorReciclaje();

        System.out.println("TEST GESTOR DE RECICLAJE");

        UsuarioDelHogar usuario = new UsuarioDelHogar(1, "Kevin Galeas", "kevin@mail.com", "0991234567", "Quito Norte", "pass1234", "Activo");
        LugarDeAcopio lugar1 = new LugarDeAcopio(1, "Punto Eco Norte", "Av. Amazonas y Naciones Unidas", "08:00 - 17:00", "Plástico, Vidrio, Papel", "Disponible");
        GuiaDeReciclaje guia1 = new GuiaDeReciclaje(101, "Plástico", "Enjuagar y aplastar botellas PET.");
        ReporteDePuntoCritico reporte1 = new ReporteDePuntoCritico(10, "Esquina Norte", "Contenedor lleno", "evidencia_10.jpg");
        EntregaDeReciclaje entrega1 = new EntregaDeReciclaje(1, "Plástico", 4.0, new Date(), "Pendiente", "Botellas limpias", lugar1, new PagoDeReciclaje());
        PagoDeReciclaje pago1 = new PagoDeReciclaje();

        System.out.println("Crear usuario (true): " + gestor.crearUsuario(usuario));
        System.out.println("Iniciar sesión (no null): " + (gestor.iniciarSesion("kevin@mail.com", "pass1234") != null));

        System.out.println("Crear lugar1 (true): " + gestor.crearLugarDeAcopio(lugar1));
        System.out.println("Crear lugar1 duplicado (false): " + gestor.crearLugarDeAcopio(new LugarDeAcopio(lugar1)));
        System.out.println("Crear guia1 (true): " + gestor.crearGuiaDeReciclaje(guia1));

        System.out.println("Registrar reporte en lugar1 (true): " + gestor.registrarReporte(lugar1, reporte1));
        System.out.println("Resolver reporte (true): " + gestor.resolverReporte(lugar1, reporte1, "Limpieza completada"));

        System.out.println("Crear entrega1 (true): " + gestor.crearEntrega(entrega1));
        System.out.println("Validar entrega1 (true): " + gestor.validarEntrega(entrega1));
        System.out.println("Procesar pago1 (true): " + gestor.procesarPago(entrega1, pago1));

        System.out.println("\nResumen del gestor:\n" + gestor);
        System.out.println("------------------------------");
    }
}