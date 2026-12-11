package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class GuiaDeReciclajeTest {

    private GuiaDeReciclaje guiaTest;

    @BeforeEach
    public void setUp() {
        guiaTest = new GuiaDeReciclaje(
                1,
                "Plástico",
                "Enjuagar y aplastar botellas PET antes de depositar."
        );
    }

    @Test
    @Order(1)
    public void testConstructorYGetters() {
        assertNotNull(guiaTest);
        assertEquals(1, guiaTest.getIdDeGuia());
        assertEquals("Plástico", guiaTest.getCategoria());
        assertEquals("Enjuagar y aplastar botellas PET antes de depositar.", guiaTest.getTituloEInstrucciones());
        assertTrue(guiaTest.getIdDeGuia() > 0);
        assertFalse(guiaTest.getCategoria().equals("Sin clasificar"));
    }

    @Test
    @Order(2)
    public void testLogicaDeSettersYValidaciones() {
        guiaTest.setIdDeGuia(4);
        guiaTest.setCategoria("Vidrio");
        guiaTest.setTituloEInstrucciones("Separar botellas de vidrio limpias y sin tapas metálicas.");

        assertEquals(4, guiaTest.getIdDeGuia());
        assertEquals("Vidrio", guiaTest.getCategoria());
        assertEquals("Separar botellas de vidrio limpias y sin tapas metálicas.", guiaTest.getTituloEInstrucciones());
        assertTrue(guiaTest.toString().contains("Categoría: Vidrio"));
        assertFalse(guiaTest.getCategoria().equals("Plástico"));

        guiaTest.setCategoria("Papel");
        assertEquals("Papel", guiaTest.getCategoria());

        guiaTest.setCategoria("Orgánico");
        assertEquals("Orgánico", guiaTest.getCategoria());
    }

    @Test
    @Order(3)
    public void testSettersConDatosInvalidos() {
        guiaTest.setIdDeGuia(-2);
        guiaTest.setTituloEInstrucciones("   ");
        guiaTest.setCategoria("Metal");

        assertEquals(1, guiaTest.getIdDeGuia());
        assertEquals("Enjuagar y aplastar botellas PET antes de depositar.", guiaTest.getTituloEInstrucciones());
        assertTrue(guiaTest.getIdDeGuia() > 0);
        assertNotNull(guiaTest.getTituloEInstrucciones());

        assertEquals("Sin clasificar", guiaTest.getCategoria());
        assertFalse(guiaTest.getCategoria().equals("Metal"));

        guiaTest.setCategoria(null);
        assertEquals("Sin clasificar", guiaTest.getCategoria());
    }

    @Test
    @Order(4)
    public void testEqualsYHashCode() {
        GuiaDeReciclaje mismoId = new GuiaDeReciclaje(1, "Papel", "Otra descripción.");
        GuiaDeReciclaje otroId = new GuiaDeReciclaje(2, "Plástico", "Otra guía.");

        assertEquals(guiaTest, mismoId);
        assertEquals(guiaTest.hashCode(), mismoId.hashCode());
        assertNotEquals(guiaTest, otroId);
    }
}