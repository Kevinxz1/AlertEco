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
        assertTrue(pago.getIdDePago() > 0);
        assertEquals(1.0, pago.getMontoDePago(), 0.001);
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYCalculoMonto() {
        pago.setMontoDePago(18.75);
        assertEquals(18.75, pago.getMontoDePago(), 0.001);

        assertEquals(2.50, PagoDeReciclaje.calcularMonto("Plástico", 5.0), 0.001);
        assertEquals(1.50, PagoDeReciclaje.calcularMonto("Vidrio", 5.0), 0.001);
        assertEquals(1.25, PagoDeReciclaje.calcularMonto("Papel", 5.0), 0.001);
        assertEquals(0.0, PagoDeReciclaje.calcularMonto("Plástico", -2.0), 0.001);

        PagoDeReciclaje otroPago = new PagoDeReciclaje(5.0);
        assertEquals(pago, pago);
        assertEquals(pago.hashCode(), pago.hashCode());
        assertNotEquals(pago, otroPago);
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        double montoInicial = pago.getMontoDePago();

        pago.setMontoDePago(0);
        pago.setMontoDePago(-10.5);

        assertEquals(montoInicial, pago.getMontoDePago(), 0.001);
    }
}