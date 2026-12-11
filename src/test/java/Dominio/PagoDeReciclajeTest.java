package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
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
        assertEquals(1, pago.getIdDePago());
        assertEquals(1.0, pago.getMontoDePago(), 0.001);
        assertTrue(pago.getIdDePago() > 0);
        assertTrue(pago.getMontoDePago() > 0);
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYCalculoMonto() {
        pago.setIdDePago(10);
        pago.setMontoDePago(18.75);

        assertEquals(10, pago.getIdDePago());
        assertEquals(18.75, pago.getMontoDePago(), 0.001);

        assertEquals(2.50, PagoDeReciclaje.calcularMonto("Plástico", 5.0), 0.001);
        assertEquals(1.50, PagoDeReciclaje.calcularMonto("Vidrio", 5.0), 0.001);
        assertEquals(1.25, PagoDeReciclaje.calcularMonto("Papel", 5.0), 0.001);
        assertEquals(0.0, PagoDeReciclaje.calcularMonto("Plástico", -2.0), 0.001);

        PagoDeReciclaje mismoId = new PagoDeReciclaje(10, 5.0);
        assertEquals(pago, mismoId);
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        int idInicial = pago.getIdDePago();
        double montoInicial = pago.getMontoDePago();

        pago.setIdDePago(-5);
        pago.setMontoDePago(0);
        pago.setMontoDePago(-10.5);

        assertEquals(idInicial, pago.getIdDePago());
        assertEquals(montoInicial, pago.getMontoDePago(), 0.001);
    }
}