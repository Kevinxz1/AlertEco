package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReporteDePuntoCriticoTest {

    private ReporteDePuntoCritico reporte;

    @BeforeEach
    void setUp() {
        reporte = new ReporteDePuntoCritico();
    }

    @Test
    @Order(1)
    void testConstructorYGetters() {
        assertNotNull(reporte);
        assertEquals(1, reporte.getIdDeReporte());
        assertEquals("Sector Centro Norte, esquina principal", reporte.getSectorReferenciaDeUbicacion());
        assertEquals("Acumulación de residuos sólidos", reporte.getDescripcionDelProblema());
        assertEquals("evidencia_01.jpg", reporte.getFotografiaDeEvidencia());
        assertEquals("Abierto", reporte.getEstado());
        assertNotNull(reporte.getLugarDeAcopio());
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYValidaciones() {
        LugarDeAcopio nuevoLugar = new LugarDeAcopio(
                3, "Punto Eco Carolina", "Parque La Carolina", "08:00 - 18:00", "Cartón, Plástico", "Activo");

        reporte.setIdDeReporte(12);
        reporte.setSectorReferenciaDeUbicacion("La Carolina, entrada sur");
        reporte.setDescripcionDelProblema("Contenedor desbordado");
        reporte.setFotografiaDeEvidencia("foto_carolina.png");
        reporte.setEstado("Resuelto");
        reporte.setLugarDeAcopio(nuevoLugar);

        assertEquals(12, reporte.getIdDeReporte());
        assertEquals("La Carolina, entrada sur", reporte.getSectorReferenciaDeUbicacion());
        assertEquals("Contenedor desbordado", reporte.getDescripcionDelProblema());
        assertEquals("foto_carolina.png", reporte.getFotografiaDeEvidencia());
        assertEquals("Resuelto", reporte.getEstado());
        assertEquals(nuevoLugar, reporte.getLugarDeAcopio());

        ReporteDePuntoCritico mismoId = new ReporteDePuntoCritico(
                12, "Otro sector", "Otro problema", "otra.jpg", "Abierto", nuevoLugar);
        assertEquals(reporte, mismoId);
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        int idInicial = reporte.getIdDeReporte();
        String sectorInicial = reporte.getSectorReferenciaDeUbicacion();
        String descInicial = reporte.getDescripcionDelProblema();
        String fotoInicial = reporte.getFotografiaDeEvidencia();
        String estadoInicial = reporte.getEstado();
        LugarDeAcopio lugarInicial = reporte.getLugarDeAcopio();

        reporte.setIdDeReporte(-3);
        reporte.setSectorReferenciaDeUbicacion("");
        reporte.setDescripcionDelProblema("   ");
        reporte.setFotografiaDeEvidencia(null);
        reporte.setEstado("");
        reporte.setLugarDeAcopio(null);

        assertEquals(idInicial, reporte.getIdDeReporte());
        assertEquals(sectorInicial, reporte.getSectorReferenciaDeUbicacion());
        assertEquals(descInicial, reporte.getDescripcionDelProblema());
        assertEquals(fotoInicial, reporte.getFotografiaDeEvidencia());
        assertEquals(estadoInicial, reporte.getEstado());
        assertEquals(lugarInicial, reporte.getLugarDeAcopio());
    }
}