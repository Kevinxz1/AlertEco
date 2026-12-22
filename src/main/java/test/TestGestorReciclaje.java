package test;

import Dominio.*;
import java.util.Date;

public class TestGestorReciclaje {

    public void probarGestorReciclaje() {
        GestorReciclaje gestor = GestorReciclaje.getInstancia();

        System.out.println("TEST GESTOR DE RECICLAJE");

        UsuarioDelHogar usuario = new UsuarioDelHogar(
                "Kevin Galeas", "kevin@mail.com", "0991234567",
                "Quito Norte", "pass1234", "Activo");
        Recolector recolector = new Recolector(
                "Luis Hamilton", "luis@recolector.com", "0987654321",
                "Ruta Norte", "rec12345", "Activo", Zona.NORTE);

        LugarDeAcopio lugar1 = new LugarDeAcopio(
                "Punto Eco Norte", "Av. Amazonas y Naciones Unidas", Sector.LA_CAROLINA,
                "08:00 - 17:00", "Plástico, Vidrio, Papel", EstadoAcopio.DISPONIBLE);

        GuiaDeReciclaje guia1 = new GuiaDeReciclaje(
                "Plástico", "Enjuagar y aplastar botellas PET.");
        EntregaDeReciclaje entrega1 = new EntregaDeReciclaje(
                "Plástico", 4.0, new Date(), "Botellas limpias", usuario, lugar1);

        // CRUD Usuarios
        System.out.println("Crear usuario hogar (true): " + gestor.crearUsuario(usuario));
        System.out.println("Crear usuario duplicado (false): " + gestor.crearUsuario(usuario));
        System.out.println("Crear recolector (true): " + gestor.crearUsuario(recolector));
        System.out.println("Buscar por correo (no null): " + (gestor.buscarUsuario("kevin@mail.com") != null));
        System.out.println("Iniciar sesión (no null): " + (gestor.iniciarSesion("kevin@mail.com", "pass1234") != null));

        UsuarioDelHogar usuarioEditado = new UsuarioDelHogar(
                "Kevin Galeas J.", "kevin@mail.com", "0991234567",
                "Quito Centro Norte", "pass1234", "Activo");
        System.out.println("Editar usuario por correo (true): " + gestor.editarUsuario("kevin@mail.com", usuarioEditado));

        // CRUD Lugares y Guías
        System.out.println("Crear lugar1 (true): " + gestor.crearLugarDeAcopio(lugar1));
        System.out.println("Crear lugar duplicado (false): " + gestor.crearLugarDeAcopio(lugar1));
        System.out.println("Crear guia1 (true): " + gestor.crearGuiaDeReciclaje(guia1));

        // Entregas y pago compuesto
        System.out.println("Crear entrega1 (true): " + gestor.crearEntrega(entrega1));
        System.out.println("Pago de entrega1: $" + entrega1.consultarPago().getMontoDePago());

        // Flujo de puntos críticos: Recolector actualiza estado -> Gestor notifica
        System.out.println("Recolector marca lugar1 como LLENO (true): " +
                recolector.actualizarEstadoAcopio(lugar1, EstadoAcopio.LLENO));
        System.out.println("\nNotificación del gestor:\n" + gestor.notificar());

        // Eliminación por correo
        System.out.println("\nEliminar usuario por correo (true): " + gestor.eliminarUsuario("kevin@mail.com"));
        System.out.println("Buscar usuario eliminado (null): " + (gestor.buscarUsuario("kevin@mail.com") == null));

        System.out.println("\nResumen del gestor:\n" + gestor);
        System.out.println("------------------------------");
    }
}