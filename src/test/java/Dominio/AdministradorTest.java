package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdministradorTest {

    private Administrador adminTest;

    @BeforeEach
    void setUp() {
        adminTest = new Administrador(
                1,
                "Admin Principal",
                "admin@alerteco.com",
                "0991112233",
                "Centro Norte",
                "Admin1234",
                "Activo",
                "Total"
        );
    }

    @Test
    void testConstructorYGetters() {
        assertEquals(1, adminTest.getIdUsuario());
        assertEquals("Admin Principal", adminTest.getNombresYApellidos());
        assertEquals("admin@alerteco.com", adminTest.getCorreoElectronico());
        assertEquals("Total", adminTest.getNivelAcceso());
        assertTrue(adminTest.validarCredenciales("admin@alerteco.com", "Admin1234"));
    }

    @Test
    void testSetNivelAcceso() {
        adminTest.setNivelAcceso("Moderador");
        assertEquals("Moderador", adminTest.getNivelAcceso());

        // No debe aceptar valores vacíos
        adminTest.setNivelAcceso("");
        assertEquals("Moderador", adminTest.getNivelAcceso());
    }

    @Test
    void testConstructorCopiaYEquals() {
        Administrador copia = new Administrador(adminTest);
        assertEquals(adminTest, copia);
        assertEquals(adminTest.getNivelAcceso(), copia.getNivelAcceso());
    }
}