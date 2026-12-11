package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LugarDeAcopioTest {

    private LugarDeAcopio lugar;

    @BeforeEach
    void setUp() {
        lugar = new LugarDeAcopio();
    }

    @Test
    @Order(1)
    void testConstructorYGetters() {
        assertNotNull(lugar);
        assertEquals(1, lugar.getIdDelLugar());
        assertEquals("Punto Eco Norte", lugar.getNombreDelCentroDeAcopio());
        assertEquals("Av. Amazonas y Naciones Unidas", lugar.getDireccionSector());
        assertEquals("Lunes a Sábado 08:00 - 17:00", lugar.getHorarioDeAtencion());
        assertEquals("Plástico, Vidrio, Papel", lugar.getMaterialesAceptados());
        assertEquals("Activo", lugar.getEstado());
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYActivarDesactivar() {
        lugar.setIdDelLugar(5);
        lugar.setNombreDelCentroDeAcopio("Centro Recicla Sur");
        lugar.setDireccionSector("Av. Maldonado y Morán Valverde");
        lugar.setHorarioDeAtencion("Lunes a Viernes 09:00 - 18:00");
        lugar.setMaterialesAceptados("Vidrio y Cartón");
        lugar.setEstado("Lleno");

        assertEquals(5, lugar.getIdDelLugar());
        assertEquals("Centro Recicla Sur", lugar.getNombreDelCentroDeAcopio());
        assertEquals("Av. Maldonado y Morán Valverde", lugar.getDireccionSector());
        assertEquals("Lunes a Viernes 09:00 - 18:00", lugar.getHorarioDeAtencion());
        assertEquals("Vidrio y Cartón", lugar.getMaterialesAceptados());
        assertEquals("Lleno", lugar.getEstado());

        lugar.desactivar();
        assertEquals("Inactivo", lugar.getEstado());

        lugar.activar();
        assertEquals("Activo", lugar.getEstado());

        LugarDeAcopio mismoId = new LugarDeAcopio(5, "Otro nombre", "Otro sector", "08:00 - 12:00", "Papel", "Activo");
        assertEquals(lugar, mismoId);
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        int idInicial = lugar.getIdDelLugar();
        String nombreInicial = lugar.getNombreDelCentroDeAcopio();
        String direccionInicial = lugar.getDireccionSector();
        String horarioInicial = lugar.getHorarioDeAtencion();
        String materialesInicial = lugar.getMaterialesAceptados();
        String estadoInicial = lugar.getEstado();

        lugar.setIdDelLugar(0);
        lugar.setNombreDelCentroDeAcopio("");
        lugar.setDireccionSector("   ");
        lugar.setHorarioDeAtencion(null);
        lugar.setMaterialesAceptados("");
        lugar.setEstado(null);

        assertEquals(idInicial, lugar.getIdDelLugar());
        assertEquals(nombreInicial, lugar.getNombreDelCentroDeAcopio());
        assertEquals(direccionInicial, lugar.getDireccionSector());
        assertEquals(horarioInicial, lugar.getHorarioDeAtencion());
        assertEquals(materialesInicial, lugar.getMaterialesAceptados());
        assertEquals(estadoInicial, lugar.getEstado());
    }
}