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
    private ReporteDePuntoCritico reporte;

    @BeforeEach
    void setUp() {
        gestor = new GestorReciclaje();
        usuario = new UsuarioDelHogar(
                1, "Kevin Galeas", "kevin@gmail.com", "0999999999",
                "Centro Norte", "12345678", "Activo");
        recolector = new Recolector(
                2, "Luis Hamilton", "luis@recolector.com", "0987654321",
                "Ruta Norte", "rec12345", "Activo", "Zona Norte");
        lugar = new LugarDeAcopio(
                1, "Punto Eco Norte", "Av. Amazonas", "08:00 - 17:00", "Plástico", "Activo");
        guia = new GuiaDeReciclaje(1, "Plástico", "Enjuagar y aplastar botellas PET");
        entrega = new EntregaDeReciclaje(1, "Plástico", 4.0, new Date(), "Botellas limpias", lugar);
        reporte = new ReporteDePuntoCritico(1, "Esquina Norte", "Contenedor lleno", "foto1.jpg", "Abierto", lugar);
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
                1, "Kevin Galeas J.", "kevin.nuevo@gmail.com", "0999999999",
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
        assertEquals(1, gestor.getLugaresDeAcopio().length);

        LugarDeAcopio lugarEditado = new LugarDeAcopio(
                1, "Punto Eco Centro", "Av. Patria", "09:00 - 18:00", "Vidrio", "Activo");
        assertTrue(gestor.editarLugarDeAcopio(0, lugarEditado));
        assertEquals("Punto Eco Centro", gestor.getLugaresDeAcopio()[0].getNombreDelCentroDeAcopio());

        assertTrue(gestor.eliminarLugarDeAcopio(0));
        assertEquals(0, gestor.getLugaresDeAcopio().length);
    }

    @Test
    void testCrudGuias() {
        assertTrue(gestor.crearGuiaDeReciclaje(guia));
        assertFalse(gestor.crearGuiaDeReciclaje(guia)); // Duplicado
        assertTrue(gestor.consultarGuiasDeReciclaje().contains("Enjuagar y aplastar botellas PET"));

        GuiaDeReciclaje guiaEditada = new GuiaDeReciclaje(1, "Vidrio", "Separar por color.");
        assertTrue(gestor.editarGuiaDeReciclaje(0, guiaEditada));
        assertEquals("Vidrio", gestor.getGuiasDeReciclaje()[0].getCategoria());

        assertTrue(gestor.eliminarGuiaDeReciclaje(0));
        assertEquals(0, gestor.getGuiasDeReciclaje().length);
    }

    @Test
    void testEntregasYPagoCompuesto() {
        assertTrue(gestor.crearUsuario(usuario));
        assertTrue(gestor.crearEntrega(usuario, entrega));
        assertFalse(gestor.crearEntrega(usuario, entrega)); // Duplicada

        assertEquals(1, gestor.getEntregas().length);
        assertEquals(1, usuario.getEntregas().length);
        assertEquals(2.0, entrega.consultarPago().getMontoDePago(), 0.001); // 4.0 kg plástico * 0.50
    }

    @Test
    void testVisibilidadDeReportesEntreRecolectorYUsuarioDelHogar() {
        assertTrue(gestor.crearUsuario(usuario));
        assertTrue(gestor.crearUsuario(recolector));
        assertTrue(recolector.levantarReporte(reporte));

        ReporteDePuntoCritico[] todos = gestor.obtenerTodosLosReportes();
        assertEquals(1, todos.length);

        String vista = usuario.visualizarReportes(todos);
        assertTrue(vista.contains("Contenedor lleno"));
        assertTrue(vista.contains("Punto Eco Norte"));
    }
}