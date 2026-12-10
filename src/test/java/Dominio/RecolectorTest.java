package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecolectorTest {

    private Recolector recolectorTest;

    @BeforeEach
    void setUp() {
        recolectorTest = new Recolector(
                10,
                "Hamilton Recolector",
                "hamilton@recolector.com",
                "0994445566",
                "Ruta Norte",
                "Rec12345!",
                "Activo",
                "Zona Norte"
        );
    }

    @Test
    void testConstructorParametrizadoYGetters() {
        assertEquals(10, recolectorTest.getIdUsuario());
        assertEquals("Hamilton Recolector", recolectorTest.getNombresYApellidos());
        assertEquals("hamilton@recolector.com", recolectorTest.getCorreoElectronico());
        assertEquals("0994445566", recolectorTest.getTelefonoDeContacto());
        assertEquals("Ruta Norte", recolectorTest.getSectorDireccion());
        assertEquals("Rec12345!", recolectorTest.getContrasena());
        assertEquals("Activo", recolectorTest.getEstadoDeLaCuenta());
        assertEquals("Zona Norte", recolectorTest.getZonaAsignada());
        assertFalse(recolectorTest.getEstadoDeLaCuenta().equals("Inactivo"));
    }

    @Test
    void testSetZonaAsignada() {
        recolectorTest.setZonaAsignada("Zona Sur");
        assertEquals("Zona Sur", recolectorTest.getZonaAsignada());

        // No debe cambiar si es vacío o nulo
        recolectorTest.setZonaAsignada("   ");
        assertEquals("Zona Sur", recolectorTest.getZonaAsignada());
    }

    @Test
    void testConstructorCopiaYEquals() {
        Recolector copia = new Recolector(recolectorTest);
        assertEquals(recolectorTest, copia);
        assertEquals(recolectorTest.getZonaAsignada(), copia.getZonaAsignada());
    }
}