package Dominio;

import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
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
        assertTrue(recordatorio.getFechaYHora().isAfter(LocalDateTime.now()));
        assertEquals("Semanal", recordatorio.getFrecuencia());
    }

    @Test
    @Order(2)
    void testLogicaDeSettersYValidaciones() {
        LocalDateTime fechaFutura = LocalDateTime.now().plusDays(10);
        recordatorio.setIdDeRecordatorio(4);
        recordatorio.setTituloActividad("Entregar botellas PET");
        recordatorio.setFechaYHora(fechaFutura);
        recordatorio.setFrecuencia("Quincenal");

        assertEquals(4, recordatorio.getIdDeRecordatorio());
        assertEquals("Entregar botellas PET", recordatorio.getTituloActividad());
        assertEquals(fechaFutura, recordatorio.getFechaYHora());
        assertEquals("Quincenal", recordatorio.getFrecuencia());

        Recordatorio mismoId = new Recordatorio(4, "Otro título", LocalDateTime.now().plusDays(5), "Mensual");
        assertEquals(recordatorio, mismoId);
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
        recordatorio.setFechaYHora(LocalDateTime.now().minusDays(2));
        recordatorio.setFrecuencia("");

        assertEquals(idInicial, recordatorio.getIdDeRecordatorio());
        assertEquals(tituloInicial, recordatorio.getTituloActividad());
        assertEquals(fechaInicial, recordatorio.getFechaYHora());
        assertEquals(frecuenciaInicial, recordatorio.getFrecuencia());
    }
}