package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecolectorTest {

    private Recolector recolectorTest;
    private LugarDeAcopio lugarPrueba;
    private ReporteDePuntoCritico reporte1;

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
        lugarPrueba = new LugarDeAcopio();
        reporte1 = new ReporteDePuntoCritico(
                1, "Av. Amazonas", "Contenedor desbordado", "foto1.jpg", "Abierto", lugarPrueba);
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
        assertTrue(recolectorTest.validarCredenciales("hamilton@recolector.com", "Rec12345!"));
        assertFalse(recolectorTest.getEstadoDeLaCuenta().equals("Inactivo"));
    }

    @Test
    void testSetZonaAsignada() {
        recolectorTest.setZonaAsignada("Zona Sur");
        assertEquals("Zona Sur", recolectorTest.getZonaAsignada());

        recolectorTest.setZonaAsignada("   ");
        assertEquals("Zona Sur", recolectorTest.getZonaAsignada());
    }

    @Test
    void testCrudReportes() {
        assertTrue(recolectorTest.levantarReporte(reporte1));
        assertFalse(recolectorTest.levantarReporte(reporte1)); // No duplicados
        assertEquals(1, recolectorTest.getReportes().length);
        assertTrue(recolectorTest.consultarReporte().contains("Contenedor desbordado"));

        ReporteDePuntoCritico reporteActualizado = new ReporteDePuntoCritico(
                1, "Av. Amazonas", "Contenedor vaciado", "foto2.jpg", "Resuelto", lugarPrueba);
        assertTrue(recolectorTest.actualizarReporte(0, reporteActualizado));
        assertEquals("Resuelto", recolectorTest.getReportes()[0].getEstado());

        assertTrue(recolectorTest.eliminarReporte(0));
        assertEquals(0, recolectorTest.getReportes().length);
    }

    @Test
    void testEquals() {
        Recolector mismoId = new Recolector(
                10, "Otro Nombre", "otro@recolector.com", "0990000000",
                "Otra Ruta", "Clave1234", "Activo", "Zona Centro");
        assertEquals(recolectorTest, mismoId);
    }
}