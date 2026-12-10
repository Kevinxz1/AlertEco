package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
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

        // Buscar
        assertNotNull(usuarioTest.buscarRecordatorio(0));
        assertNotNull(usuarioTest.buscarRecordatorio("Sacar plástico"));

        // Editar
        Recordatorio actualizado = new Recordatorio(2, "Sacar vidrio", LocalDateTime.now().plusDays(2), "Quincenal");
        assertTrue(usuarioTest.editarRecordatorio(0, actualizado));
        assertEquals("Sacar vidrio", usuarioTest.buscarRecordatorio(0).getTituloActividad());

        // Eliminar
        assertTrue(usuarioTest.eliminarRecordatorio(0));
        assertEquals(0, usuarioTest.getRecordatorios().length);
    }

    @Test
    void testConstructorCopiaYEquals() {
        usuarioTest.crearRecordatorio(recordatorio1);
        UsuarioDelHogar copia = new UsuarioDelHogar(usuarioTest);
        assertEquals(usuarioTest, copia);
        assertEquals(1, copia.getRecordatorios().length);
    }
}