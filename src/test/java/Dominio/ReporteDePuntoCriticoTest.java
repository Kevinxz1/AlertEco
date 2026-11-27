package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.Date;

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
        assertEquals("Pendiente", reporte.getEstado());
        assertEquals("Sin resolución", reporte.getNotaDeResolucion());
        assertNotNull(reporte.getFechaDeCierre());
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYValidaciones() {
        Date fecha = new Date();
        reporte.setIdDeReporte(12);
        reporte.setSectorReferenciaDeUbicacion("La Carolina, entrada sur");
        reporte.setDescripcionDelProblema("Contenedor desbordado");
        reporte.setFotografiaDeEvidencia("foto_carolina.png");
        reporte.setEstado("Resuelto");
        reporte.setNotaDeResolucion("Retirado por cuadrilla municipal");
        reporte.setFechaDeCierre(fecha);

        assertEquals(12, reporte.getIdDeReporte());
        assertEquals("La Carolina, entrada sur", reporte.getSectorReferenciaDeUbicacion());
        assertEquals("Contenedor desbordado", reporte.getDescripcionDelProblema());
        assertEquals("foto_carolina.png", reporte.getFotografiaDeEvidencia());
        assertEquals("Resuelto", reporte.getEstado());
        assertEquals("Retirado por cuadrilla municipal", reporte.getNotaDeResolucion());
        assertEquals(fecha, reporte.getFechaDeCierre());
        assertTrue(reporte.tieneMismoEstado("resuelto"));

        ReporteDePuntoCritico copia = new ReporteDePuntoCritico(reporte);
        assertEquals(reporte, copia);
        assertTrue(reporte.actualizarReporte("Zona despejada", "Cerrado", "Verificado en sitio"));
        assertEquals("Cerrado", reporte.getEstado());
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        int idInicial = reporte.getIdDeReporte();
        String sectorInicial = reporte.getSectorReferenciaDeUbicacion();
        String descInicial = reporte.getDescripcionDelProblema();
        String fotoInicial = reporte.getFotografiaDeEvidencia();
        String estadoInicial = reporte.getEstado();
        String notaInicial = reporte.getNotaDeResolucion();
        Date fechaInicial = reporte.getFechaDeCierre();

        reporte.setIdDeReporte(-3);
        reporte.setSectorReferenciaDeUbicacion("");
        reporte.setDescripcionDelProblema("   ");
        reporte.setFotografiaDeEvidencia(null);
        reporte.setEstado("");
        reporte.setNotaDeResolucion(null);
        reporte.setFechaDeCierre(null);

        assertEquals(idInicial, reporte.getIdDeReporte());
        assertEquals(sectorInicial, reporte.getSectorReferenciaDeUbicacion());
        assertEquals(descInicial, reporte.getDescripcionDelProblema());
        assertEquals(fotoInicial, reporte.getFotografiaDeEvidencia());
        assertEquals(estadoInicial, reporte.getEstado());
        assertEquals(notaInicial, reporte.getNotaDeResolucion());
        assertEquals(fechaInicial, reporte.getFechaDeCierre());

        assertFalse(reporte.actualizarReporte("", "Cerrado", "Nota"));
        assertFalse(reporte.actualizarReporte((ReporteDePuntoCritico) null));
        assertFalse(reporte.tieneMismoEstado((ReporteDePuntoCritico) null));
    }
}