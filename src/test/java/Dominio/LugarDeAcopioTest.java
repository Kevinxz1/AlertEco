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
        assertTrue(lugar.getIdDelLugar() > 0);
        assertEquals("Punto Eco Norte", lugar.getNombreDelCentroDeAcopio());
        assertEquals("Av. Amazonas y Naciones Unidas", lugar.getDireccion());
        assertEquals(Sector.LA_CAROLINA, lugar.getSector());
        assertEquals("Lunes a Sábado 08:00 - 17:00", lugar.getHorarioDeAtencion());
        assertEquals("Plástico, Vidrio, Papel", lugar.getMaterialesAceptados());
        assertEquals(EstadoAcopio.DISPONIBLE, lugar.getEstado());
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYActivarDesactivar() {
        lugar.setNombreDelCentroDeAcopio("Centro Recicla Sur");
        lugar.setDireccion("Av. Maldonado y Morán Valverde");
        lugar.setSector(Sector.OTRO);
        lugar.setHorarioDeAtencion("Lunes a Viernes 09:00 - 18:00");
        lugar.setMaterialesAceptados("Vidrio y Cartón");
        lugar.setEstado(EstadoAcopio.VACIO);

        assertEquals("Centro Recicla Sur", lugar.getNombreDelCentroDeAcopio());
        assertEquals("Av. Maldonado y Morán Valverde", lugar.getDireccion());
        assertEquals(Sector.OTRO, lugar.getSector());
        assertEquals("Lunes a Viernes 09:00 - 18:00", lugar.getHorarioDeAtencion());
        assertEquals("Vidrio y Cartón", lugar.getMaterialesAceptados());
        assertEquals(EstadoAcopio.VACIO, lugar.getEstado());

        lugar.desactivar();
        assertEquals(EstadoAcopio.LLENO, lugar.getEstado());

        lugar.activar();
        assertEquals(EstadoAcopio.DISPONIBLE, lugar.getEstado());
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        String nombreInicial = lugar.getNombreDelCentroDeAcopio();
        String direccionInicial = lugar.getDireccion();
        Sector sectorInicial = lugar.getSector();
        String horarioInicial = lugar.getHorarioDeAtencion();
        String materialesInicial = lugar.getMaterialesAceptados();
        EstadoAcopio estadoInicial = lugar.getEstado();

        lugar.setNombreDelCentroDeAcopio("");
        lugar.setDireccion("   ");
        lugar.setSector(null);
        lugar.setHorarioDeAtencion(null);
        lugar.setMaterialesAceptados("");
        lugar.setEstado(null);

        assertEquals(nombreInicial, lugar.getNombreDelCentroDeAcopio());
        assertEquals(direccionInicial, lugar.getDireccion());
        assertEquals(sectorInicial, lugar.getSector());
        assertEquals(horarioInicial, lugar.getHorarioDeAtencion());
        assertEquals(materialesInicial, lugar.getMaterialesAceptados());
        assertEquals(estadoInicial, lugar.getEstado());
    }
}