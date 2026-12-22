package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecolectorTest {

    private Recolector recolectorTest;
    private LugarDeAcopio lugarPrueba;

    @BeforeEach
    void setUp() {
        recolectorTest = new Recolector(
                "Hamilton Recolector",
                "hamilton@recolector.com",
                "0994445566",
                "Ruta Norte",
                "Rec12345!",
                "Activo",
                Zona.NORTE
        );
        lugarPrueba = new LugarDeAcopio();
    }

    @Test
    void testConstructorParametrizadoYGetters() {
        assertTrue(recolectorTest.getIdUsuario() > 0);
        assertEquals("Hamilton Recolector", recolectorTest.getNombresYApellidos());
        assertEquals("hamilton@recolector.com", recolectorTest.getCorreoElectronico());
        assertEquals("0994445566", recolectorTest.getTelefonoDeContacto());
        assertEquals("Ruta Norte", recolectorTest.getSectorDireccion());
        assertEquals("Rec12345!", recolectorTest.getContrasena());
        assertEquals("Activo", recolectorTest.getEstadoDeLaCuenta());
        assertEquals(Zona.NORTE, recolectorTest.getZonaAsignada());
        assertEquals("Recolector", recolectorTest.obtenerRol());
        assertTrue(recolectorTest.validarCredenciales("hamilton@recolector.com", "Rec12345!"));
    }

    @Test
    void testSetZonaAsignada() {
        recolectorTest.setZonaAsignada(Zona.SUR);
        assertEquals(Zona.SUR, recolectorTest.getZonaAsignada());

        recolectorTest.setZonaAsignada(null);
        assertEquals(Zona.SUR, recolectorTest.getZonaAsignada());
    }

    @Test
    void testActualizarEstadoAcopio() {
        assertTrue(recolectorTest.actualizarEstadoAcopio(lugarPrueba, EstadoAcopio.LLENO));
        assertEquals(EstadoAcopio.LLENO, lugarPrueba.getEstado());
        assertFalse(recolectorTest.actualizarEstadoAcopio(null, EstadoAcopio.VACIO));
    }

    @Test
    void testEquals() {
        Recolector otro = new Recolector(
                "Otro Nombre", "otro@recolector.com", "0990000000",
                "Otra Ruta", "Clave1234", "Activo", Zona.CENTRO);
        assertEquals(recolectorTest, recolectorTest);
        assertNotEquals(recolectorTest, otro);
    }
}