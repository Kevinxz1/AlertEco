package Dominio;

import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EntregaDeReciclajeTest {

    private EntregaDeReciclaje entregaTest;
    private LugarDeAcopio lugarPrueba;
    private Date fechaPrueba;

    @BeforeEach
    public void setUp() {
        fechaPrueba = new Date();
        lugarPrueba = new LugarDeAcopio(
                1,
                "Punto Eco Norte",
                "Av. Amazonas y Naciones Unidas",
                "Lunes a Sábado 08:00 - 17:00",
                "Plástico, Vidrio, Papel, Cartón",
                "Activo"
        );
        entregaTest = new EntregaDeReciclaje(
                10,
                "Cartón",
                15.5,
                fechaPrueba,
                "Cajas limpias y dobladas",
                lugarPrueba
        );
    }

    @Test
    @Order(1)
    public void testConstructorYGetters() {
        assertNotNull(entregaTest);
        assertEquals(10, entregaTest.getIdEntrega());
        assertEquals("Cartón", entregaTest.getTipoDeMaterial());
        assertEquals(15.5, entregaTest.getPesoEnKg(), 0.001);
        assertEquals(fechaPrueba, entregaTest.getFechaDeEntrega());
        assertEquals("Cajas limpias y dobladas", entregaTest.getObservaciones());
        assertEquals(lugarPrueba, entregaTest.getLugarDeAcopio());
        assertTrue(entregaTest.getPesoEnKg() > 0);

        // Verifica la composición 1 a 1 con PagoDeReciclaje
        assertNotNull(entregaTest.consultarPago());
        assertEquals(10, entregaTest.consultarPago().getIdDePago());
        assertEquals(3.88, entregaTest.consultarPago().getMontoDePago(), 0.001);
    }

    @Test
    @Order(2)
    public void testLogicaDeSettersYValidaciones() {
        Date nuevaFecha = new Date();
        LugarDeAcopio nuevoLugar = new LugarDeAcopio(
                2, "Punto Eco Sur", "Av. Maldonado", "08:00 - 16:00", "Vidrio", "Activo");

        entregaTest.setIdEntrega(25);
        entregaTest.setTipoDeMaterial("Vidrio");
        entregaTest.setPesoEnKg(10.0);
        entregaTest.setFechaDeEntrega(nuevaFecha);
        entregaTest.setObservaciones("Botellas verdes separadas");
        entregaTest.setLugarDeAcopio(nuevoLugar);

        assertEquals(25, entregaTest.getIdEntrega());
        assertEquals("Vidrio", entregaTest.getTipoDeMaterial());
        assertEquals(10.0, entregaTest.getPesoEnKg(), 0.001);
        assertEquals(nuevaFecha, entregaTest.getFechaDeEntrega());
        assertEquals("Botellas verdes separadas", entregaTest.getObservaciones());
        assertEquals(nuevoLugar, entregaTest.getLugarDeAcopio());
        assertEquals(25, entregaTest.consultarPago().getIdDePago());
        assertEquals(3.00, entregaTest.consultarPago().getMontoDePago(), 0.001);
        assertTrue(entregaTest.toString().contains("Tipo de Material: Vidrio"));
    }

    @Test
    @Order(3)
    public void testSettersConDatosInvalidos() {
        entregaTest.setIdEntrega(-1);
        entregaTest.setTipoDeMaterial("   ");
        entregaTest.setPesoEnKg(-5.0);
        entregaTest.setFechaDeEntrega(null);
        entregaTest.setObservaciones("");
        entregaTest.setLugarDeAcopio(null);

        assertEquals(10, entregaTest.getIdEntrega());
        assertEquals("Cartón", entregaTest.getTipoDeMaterial());
        assertEquals(15.5, entregaTest.getPesoEnKg(), 0.001);
        assertNotNull(entregaTest.getFechaDeEntrega());
        assertEquals("Cajas limpias y dobladas", entregaTest.getObservaciones());
        assertEquals(lugarPrueba, entregaTest.getLugarDeAcopio());
        assertFalse(entregaTest.getPesoEnKg() <= 0);
    }
}