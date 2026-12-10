package Dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class GestorReciclajeTest {

    private GestorReciclaje gestor;
    private UsuarioDelHogar usuario;
    private LugarDeAcopio lugar;
    private GuiaDeReciclaje guia;
    private EntregaDeReciclaje entrega;
    private ReporteDePuntoCritico reporte;

    @BeforeEach
    void setUp() {
        gestor = new GestorReciclaje();
        usuario = new UsuarioDelHogar(1, "Kevin Galeas", "kevin@gmail.com", "0999999999", "Centro Norte", "12345678", "Activo");
        lugar = new LugarDeAcopio(1, "Punto Eco Norte", "Av. Amazonas", "08:00 - 17:00", "Plástico", "Disponible");
        guia = new GuiaDeReciclaje(1, "Plástico", "Enjuagar y aplastar botellas PET");
        entrega = new EntregaDeReciclaje(1, "Plástico", 4.0, new Date(), "Pendiente", "Botellas limpias", lugar, new PagoDeReciclaje());
        reporte = new ReporteDePuntoCritico(1, "Esquina Norte", "Contenedor lleno", "foto1.jpg");
    }

    @Test
    void testCrudUsuariosYLogin() {
        assertTrue(gestor.crearUsuario(usuario));
        assertFalse(gestor.crearUsuario(usuario)); // Duplicado
        assertNotNull(gestor.buscarUsuario("kevin@gmail.com"));
        assertNotNull(gestor.buscarUsuarioPorNombre("Kevin Galeas"));
        assertNotNull(gestor.iniciarSesion("kevin@gmail.com", "12345678"));
        assertNull(gestor.iniciarSesion("kevin@gmail.com", "claveIncorrecta"));
        assertTrue(gestor.eliminarUsuario(0));
        assertEquals(0, gestor.getUsuarios().length);
    }

    @Test
    void testCrudLugaresYReportes() {
        assertTrue(gestor.crearLugarDeAcopio(lugar));
        assertTrue(gestor.registrarReporte(lugar, reporte));
        assertEquals(1, lugar.getReportes().length);

        assertTrue(gestor.resolverReporte(lugar, reporte, "Contenedor vaciado"));
        assertEquals("Resuelto", reporte.getEstado());
        assertEquals("Contenedor vaciado", reporte.getNotaDeResolucion());
    }

    @Test
    void testCrudGuias() {
        assertTrue(gestor.crearGuiaDeReciclaje(guia));
        assertNotNull(gestor.buscarGuiaDeReciclaje("Enjuagar y aplastar botellas PET"));
        assertTrue(gestor.eliminarGuiaDeReciclaje(0));
        assertEquals(0, gestor.getGuiasDeReciclaje().length);
    }

    @Test
    void testEntregasValidacionYPagos() {
        assertTrue(gestor.crearEntrega(entrega));
        assertTrue(gestor.validarEntrega(entrega));
        assertEquals("Validada", entrega.getEstado());

        PagoDeReciclaje pago = new PagoDeReciclaje();
        assertTrue(gestor.procesarPago(entrega, pago));
        assertEquals(1, gestor.getPagos().length);
        assertEquals("Pagado", pago.getEstadoDePago());
        assertEquals(2.0, pago.getMontoDePago()); // 4.0 kg de plástico * 0.50
    }
}