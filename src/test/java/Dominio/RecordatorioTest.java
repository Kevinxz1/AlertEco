package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RecordatorioTest {

    private Recordatorio recordatorio;

    @BeforeEach
    void setUp() {
        recordatorio = new Recordatorio();
    }

    @Test
    @Order(1)
    void testConstructorYGetters() {
        assertNotNull(recordatorio);
        assertEquals(1, recordatorio.getIdDeRecordatorio());
        assertEquals("Sacar residuos reciclables", recordatorio.getTituloActividad());
        assertNotNull(recordatorio.getFechaYHora());
        assertEquals("Semanal", recordatorio.getFrecuencia());
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYValidaciones() {
        LocalDateTime fecha = LocalDateTime.of(2026, 11, 30, 8, 30);
        recordatorio.setIdDeRecordatorio(4);
        recordatorio.setTituloActividad("Entregar botellas PET");
        recordatorio.setFechaYHora(fecha);
        recordatorio.setFrecuencia("Quincenal");

        assertEquals(4, recordatorio.getIdDeRecordatorio());
        assertEquals("Entregar botellas PET", recordatorio.getTituloActividad());
        LocalDateTime fechaFutura = LocalDateTime.now().plusDays(10);
        recordatorio.setFechaYHora(fechaFutura);
        assertEquals(fechaFutura, recordatorio.getFechaYHora());
        assertEquals("Quincenal", recordatorio.getFrecuencia());
        assertTrue(recordatorio.tieneMismaFrecuencia("quincenal"));

        Recordatorio copia = new Recordatorio(recordatorio);
        assertEquals(recordatorio, copia);
        assertTrue(recordatorio.actualizarRecordatorio("Llevar cartón al acopio", "Mensual"));
        assertEquals("Mensual", recordatorio.getFrecuencia());
    }

    @Test
    @Order(3)
    void testSettersConDatosInvalidos() {
        int idInicial = recordatorio.getIdDeRecordatorio();
        String tituloInicial = recordatorio.getTituloActividad();
        LocalDateTime fechaInicial = recordatorio.getFechaYHora();
        String frecuenciaInicial = recordatorio.getFrecuencia();

        recordatorio.setIdDeRecordatorio(0);
        recordatorio.setTituloActividad("  ");
        recordatorio.setFechaYHora(null);
        recordatorio.setFrecuencia("");

        assertEquals(idInicial, recordatorio.getIdDeRecordatorio());
        assertEquals(tituloInicial, recordatorio.getTituloActividad());
        assertEquals(fechaInicial, recordatorio.getFechaYHora());
        assertEquals(frecuenciaInicial, recordatorio.getFrecuencia());

        assertFalse(recordatorio.actualizarRecordatorio("", "Semanal"));
        assertFalse(recordatorio.actualizarRecordatorio((Recordatorio) null));
        assertFalse(recordatorio.tieneMismaFrecuencia((Recordatorio) null));
    }
}