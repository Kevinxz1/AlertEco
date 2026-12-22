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
                "Plástico",
                "Enjuagar y aplastar botellas PET antes de depositar."
        );
    }

    @Test
    @Order(1)
    public void testConstructorYGetters() {
        assertNotNull(guiaTest);
        assertTrue(guiaTest.getIdDeGuia() > 0);
        assertEquals("Plástico", guiaTest.getCategoria());
        assertEquals("Enjuagar y aplastar botellas PET antes de depositar.", guiaTest.getTituloEInstrucciones());
        assertFalse(guiaTest.getCategoria().equals("Sin clasificar"));
    }

    @Test
    @Order(2)
    public void testLogicaDeSettersYValidaciones() {
        guiaTest.setCategoria("Vidrio");
        guiaTest.setTituloEInstrucciones("Separar botellas de vidrio limpias y sin tapas metálicas.");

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
        guiaTest.setTituloEInstrucciones("   ");
        guiaTest.setCategoria("Metal");

        assertEquals("Enjuagar y aplastar botellas PET antes de depositar.", guiaTest.getTituloEInstrucciones());
        assertNotNull(guiaTest.getTituloEInstrucciones());
        assertEquals("Sin clasificar", guiaTest.getCategoria());
        assertFalse(guiaTest.getCategoria().equals("Metal"));

        guiaTest.setCategoria(null);
        assertEquals("Sin clasificar", guiaTest.getCategoria());
    }

    @Test
    @Order(4)
    public void testEqualsYHashCode() {
        GuiaDeReciclaje otroId = new GuiaDeReciclaje("Plástico", "Otra guía.");

        assertEquals(guiaTest, guiaTest);
        assertEquals(guiaTest.hashCode(), guiaTest.hashCode());
        assertNotEquals(guiaTest, otroId);
    }
}