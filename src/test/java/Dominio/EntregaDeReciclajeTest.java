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

    private UsuarioDelHogar cliente;
    private LugarDeAcopio lugar;
    private EntregaDeReciclaje entrega;

    @BeforeEach
    void setUp() {
        cliente = new UsuarioDelHogar(
                "Kevin Galeas", "kevin@gmail.com", "0999999999",
                "Centro Norte", "12345678", "Activo"
        );
        lugar = new LugarDeAcopio(
                "Punto Eco Norte", "Av. Amazonas", Sector.LA_CAROLINA,
                "08:00 - 17:00", "Plástico, Vidrio, Papel", EstadoAcopio.DISPONIBLE
        );
        entrega = new EntregaDeReciclaje(
                "Plástico", 4.0, new Date(), "Botellas limpias", cliente, lugar
        );
    }

    @Test
    @Order(1)
    void testConstructorYGetters() {
        assertNotNull(entrega);
        assertTrue(entrega.getIdEntrega() > 0);
        assertEquals("Plástico", entrega.getTipoDeMaterial());
        assertEquals(4.0, entrega.getPesoEnKg(), 0.001);
        assertNotNull(entrega.getFechaDeEntrega());
        assertEquals("Botellas limpias", entrega.getObservaciones());
        assertEquals(cliente, entrega.getCliente());
        assertEquals(lugar, entrega.getLugar());
        assertNotNull(entrega.consultarPago());
        assertEquals(2.0, entrega.consultarPago().getMontoDePago(), 0.001);
    }

    @Test
    @Order(2)
    void testSettersYRecalculoDePago() {
        entrega.setTipoDeMaterial("Vidrio");
        entrega.setPesoEnKg(10.0);
        entrega.setObservaciones("Frascos separados");

        assertEquals("Vidrio", entrega.getTipoDeMaterial());
        assertEquals(10.0, entrega.getPesoEnKg(), 0.001);
        assertEquals("Frascos separados", entrega.getObservaciones());
        assertEquals(3.0, entrega.consultarPago().getMontoDePago(), 0.001);
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        String materialInicial = entrega.getTipoDeMaterial();
        double pesoInicial = entrega.getPesoEnKg();
        String obsInicial = entrega.getObservaciones();

        entrega.setTipoDeMaterial("   ");
        entrega.setPesoEnKg(-5.0);
        entrega.setFechaDeEntrega(null);
        entrega.setObservaciones("");
        entrega.setCliente(null);
        entrega.setLugar(null);

        assertEquals(materialInicial, entrega.getTipoDeMaterial());
        assertEquals(pesoInicial, entrega.getPesoEnKg(), 0.001);
        assertEquals(obsInicial, entrega.getObservaciones());
        assertNotNull(entrega.getFechaDeEntrega());
        assertNotNull(entrega.getCliente());
        assertNotNull(entrega.getLugar());
    }

    @Test
    @Order(4)
    void testEqualsYHashCode() {
        EntregaDeReciclaje otra = new EntregaDeReciclaje();
        assertEquals(entrega, entrega);
        assertEquals(entrega.hashCode(), entrega.hashCode());
        assertNotEquals(entrega, otra);
    }
}