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
                "Kevin Galeas",
                "kevin@gmail.com",
                "0999999999",
                "Centro Norte",
                "12345678",
                "Activo"
        );
        recordatorio1 = new Recordatorio("Sacar plástico", LocalDateTime.now().plusDays(1), "Semanal");
    }

    @Test
    void testCrudRecordatorios() {
        assertTrue(usuarioTest.crearRecordatorio(recordatorio1));
        assertFalse(usuarioTest.crearRecordatorio(recordatorio1)); // No duplicados
        assertEquals(1, usuarioTest.getRecordatorios().length);
        assertTrue(usuarioTest.consultarRecordatorios().contains("Sacar plástico"));

        Recordatorio actualizado = new Recordatorio("Sacar vidrio", LocalDateTime.now().plusDays(2), "Quincenal");
        assertTrue(usuarioTest.editarRecordatorio(0, actualizado));
        assertEquals("Sacar vidrio", usuarioTest.getRecordatorios()[0].getTituloActividad());

        assertTrue(usuarioTest.eliminarRecordatorio(0));
        assertEquals(0, usuarioTest.getRecordatorios().length);
    }

    @Test
    void testRolYEquals() {
        assertEquals("Usuario del Hogar", usuarioTest.obtenerRol());
        UsuarioDelHogar otro = new UsuarioDelHogar(
                "Otro Usuario", "otro@gmail.com", "0988888888",
                "Sur", "clave1234", "Activo");
        assertEquals(usuarioTest, usuarioTest);
        assertNotEquals(usuarioTest, otro);
    }
}