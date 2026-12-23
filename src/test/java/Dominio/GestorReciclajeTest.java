package Dominio;

import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestorReciclajeTest {

    private GestorReciclaje gestor;
    private UsuarioDelHogar usuario;
    private Recolector recolector;
    private LugarDeAcopio lugar;
    private GuiaDeReciclaje guia;
    private EntregaDeReciclaje entrega;

    @BeforeEach
    void setUp() {
        gestor = new GestorReciclaje();

        usuario = new UsuarioDelHogar(
                "Kevin Galeas", "kevin@gmail.com", "0999999999",
                "Centro Norte", "12345678", "Activo");
        recolector = new Recolector(
                "Luis Hamilton", "luis@recolector.com", "0987654321",
                "Ruta Norte", "rec12345", "Activo", Zona.NORTE);
        lugar = new LugarDeAcopio(
                "Punto Eco Norte", "Av. Amazonas", Sector.LA_CAROLINA,
                "08:00 - 17:00", "Plástico", EstadoAcopio.DISPONIBLE);
        guia = new GuiaDeReciclaje("Plástico", "Enjuagar y aplastar botellas PET");
        entrega = new EntregaDeReciclaje("Plástico", 4.0, new Date(), "Botellas limpias", usuario, lugar);
    }

    @Test
    void testCrudUsuariosYLogin() {
        assertTrue(gestor.crearUsuario(usuario));
        assertFalse(gestor.crearUsuario(usuario)); // Duplicado
        assertNotNull(gestor.buscarUsuario("kevin@gmail.com"));
        assertNull(gestor.buscarUsuario("noexiste@gmail.com"));

        assertNotNull(gestor.iniciarSesion("kevin@gmail.com", "12345678"));
        assertNull(gestor.iniciarSesion("kevin@gmail.com", "claveIncorrecta"));

        UsuarioDelHogar editado = new UsuarioDelHogar(
                "Kevin Galeas J.", "kevin.nuevo@gmail.com", "0999999999",
                "Quito Norte", "12345678", "Activo");
        assertTrue(gestor.editarUsuario("kevin@gmail.com", editado));
        assertNull(gestor.buscarUsuario("kevin@gmail.com"));
        assertNotNull(gestor.buscarUsuario("kevin.nuevo@gmail.com"));

        assertFalse(gestor.eliminarUsuario("snr"));
        assertTrue(gestor.eliminarUsuario("kevin.nuevo@gmail.com"));
        assertEquals(0, gestor.getUsuarios().length);
    }

    @Test
    void testCrudLugares() {
        assertTrue(gestor.crearLugarDeAcopio(lugar));
        assertFalse(gestor.crearLugarDeAcopio(lugar)); // Duplicado
        assertEquals(1, gestor.getLugares().length);

        LugarDeAcopio lugarEditado = new LugarDeAcopio(
                "Punto Eco Centro", "Av. Patria", Sector.EL_EJIDO,
                "09:00 - 18:00", "Vidrio", EstadoAcopio.DISPONIBLE);
        assertTrue(gestor.editarLugarDeAcopio(0, lugarEditado));
        assertEquals("Punto Eco Centro", gestor.getLugares()[0].getNombreDelCentroDeAcopio());

        assertTrue(gestor.eliminarLugarDeAcopio(0));
        assertEquals(0, gestor.getLugares().length);
    }

    @Test
    void testCrudGuias() {
        assertTrue(gestor.crearGuiaDeReciclaje(guia));
        assertFalse(gestor.crearGuiaDeReciclaje(guia)); // Duplicado
        assertTrue(gestor.consultarGuiasDeReciclaje().contains("Enjuagar y aplastar botellas PET"));

        GuiaDeReciclaje guiaEditada = new GuiaDeReciclaje("Vidrio", "Separar por color.");
        assertTrue(gestor.editarGuiaDeReciclaje(0, guiaEditada));
        assertEquals("Vidrio", gestor.getGuias()[0].getCategoria());

        assertTrue(gestor.eliminarGuiaDeReciclaje(0));
        assertEquals(0, gestor.getGuias().length);
    }

    @Test
    void testEntregasYPagoCompuesto() {
        assertTrue(gestor.crearUsuario(usuario));
        assertTrue(gestor.crearEntrega(entrega));
        assertFalse(gestor.crearEntrega(entrega)); // Duplicada

        assertEquals(1, gestor.getEntregas().length);
        assertEquals(2.0, entrega.consultarPago().getMontoDePago(), 0.001);
    }

    @Test
    void testReportePuntoCriticoYNotificar() {
        assertTrue(gestor.crearLugarDeAcopio(lugar));
        assertTrue(recolector.actualizarEstadoAcopio(lugar, EstadoAcopio.LLENO));

        String reporte = gestor.notificar();
        assertTrue(reporte.contains("Punto Eco Norte"));
        assertTrue(reporte.contains("LLENO"));
    }

    @Test
    void testInicializar() {
        gestor.inicializar();
        assertEquals(5, gestor.getUsuarios().length);
        assertEquals(5, gestor.getLugares().length);
        assertEquals(5, gestor.getGuias().length);
        assertEquals(5, gestor.getEntregas().length);

        // No debe duplicar si se llama otra vez
        gestor.inicializar();
        assertEquals(5, gestor.getUsuarios().length);
    }

    @Test
    void testCrudEntregasYSobrecargasPorReferencia() {
        assertTrue(gestor.crearUsuario(usuario));
        assertTrue(gestor.crearEntrega(entrega));

        EntregaDeReciclaje editada = new EntregaDeReciclaje(
                "Vidrio", 6.0, new Date(), "Frascos limpios", usuario, lugar);
        assertTrue(gestor.editarEntrega(0, editada));
        assertEquals("Vidrio", gestor.getEntregas()[0].getTipoDeMaterial());

        assertTrue(gestor.eliminarEntrega(editada));
        assertEquals(0, gestor.getEntregas().length);

        assertTrue(gestor.eliminarUsuario(usuario));
        assertEquals(0, gestor.getUsuarios().length);
    }
}