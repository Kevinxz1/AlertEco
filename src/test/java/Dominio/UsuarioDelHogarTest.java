package Dominio;

import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioDelHogarTest {

    private UsuarioDelHogar usuarioTest;
    private Recordatorio recordatorio1;

    @BeforeEach
    void setUp() {
        usuarioTest = new UsuarioDelHogar(
                2,
                "Kevin Galeas",
                "kevin@gmail.com",
                "0999999999",
                "Centro Norte",
                "12345678",
                "Activo"
        );
        recordatorio1 = new Recordatorio(1, "Sacar plástico", LocalDateTime.now().plusDays(1), "Semanal");
    }

    @Test
    void testCrudRecordatorios() {
        // Crear
        assertTrue(usuarioTest.crearRecordatorio(recordatorio1));
        assertFalse(usuarioTest.crearRecordatorio(recordatorio1)); // No duplicados
        assertEquals(1, usuarioTest.getRecordatorios().length);
        assertTrue(usuarioTest.consultarRecordatorios().contains("Sacar plástico"));

        // Editar
        Recordatorio actualizado = new Recordatorio(2, "Sacar vidrio", LocalDateTime.now().plusDays(2), "Quincenal");
        assertTrue(usuarioTest.editarRecordatorio(0, actualizado));
        assertEquals("Sacar vidrio", usuarioTest.getRecordatorios()[0].getTituloActividad());

        // Eliminar
        assertTrue(usuarioTest.eliminarRecordatorio(0));
        assertEquals(0, usuarioTest.getRecordatorios().length);
    }

    @Test
    void testVisualizarReportesActivos() {
        LugarDeAcopio lugar = new LugarDeAcopio();
        ReporteDePuntoCritico[] reportes = {
                new ReporteDePuntoCritico(1, "Av. Amazonas", "Contenedor lleno", "foto1.jpg", "Abierto", lugar),
                new ReporteDePuntoCritico(2, "Av. Shyris", "Problema atendido", "foto2.jpg", "Resuelto", lugar)
        };

        String resultado = usuarioTest.visualizarReportes(reportes);
        assertTrue(resultado.contains("Contenedor lleno"));
        assertFalse(resultado.contains("Problema atendido"));
    }

    @Test
    void testEquals() {
        UsuarioDelHogar mismoId = new UsuarioDelHogar(
                2, "Otro Usuario", "otro@gmail.com", "0988888888",
                "Sur", "clave1234", "Activo");
        assertEquals(usuarioTest, mismoId);
    }
}