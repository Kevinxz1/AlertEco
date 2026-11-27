package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PagoDeReciclajeTest {

    private PagoDeReciclaje pago;

    @BeforeEach
    void setUp() {
        pago = new PagoDeReciclaje();
    }

    @Test
    @Order(1)
    void testConstructorYGetters() {
        assertNotNull(pago);
        assertTrue(pago.getIdDePago() > 0);
        assertTrue(pago.getMontoDePago() > 0);
        assertNotNull(pago.getFechaDePago());
        assertNotNull(pago.getEstadoDePago());
        assertFalse(pago.getEstadoDePago().trim().isEmpty());
        assertEquals(pago, pago.consultarPago());
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYValidaciones() {
        Date nuevaFecha = new Date();
        pago.setIdDePago(10);
        pago.setMontoDePago(18.75);
        pago.setFechaDePago(nuevaFecha);
        pago.setEstadoDePago("En proceso");

        assertEquals(10, pago.getIdDePago());
        assertEquals(18.75, pago.getMontoDePago());
        assertEquals(nuevaFecha, pago.getFechaDePago());
        assertEquals("En proceso", pago.getEstadoDePago());

        pago.generarPago();
        assertNotNull(pago.getEstadoDePago());
        assertFalse(pago.getEstadoDePago().trim().isEmpty());

        PagoDeReciclaje copia = new PagoDeReciclaje(pago);
        assertTrue(pago.equals(copia));
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        int idInicial = pago.getIdDePago();
        double montoInicial = pago.getMontoDePago();
        Date fechaInicial = pago.getFechaDePago();
        String estadoInicial = pago.getEstadoDePago();

        pago.setIdDePago(-5);
        pago.setMontoDePago(0);
        pago.setFechaDePago(null);
        pago.setEstadoDePago("   ");

        assertEquals(idInicial, pago.getIdDePago());
        assertEquals(montoInicial, pago.getMontoDePago());
        assertEquals(fechaInicial, pago.getFechaDePago());
        assertEquals(estadoInicial, pago.getEstadoDePago());
    }
}