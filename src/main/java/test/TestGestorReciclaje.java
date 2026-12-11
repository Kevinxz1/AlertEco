package test;

import Dominio.*;
import java.util.Date;

public class TestGestorReciclaje {

    public void probarGestorReciclaje() {
        GestorReciclaje gestor = new GestorReciclaje();

        System.out.println("TEST GESTOR DE RECICLAJE");

        UsuarioDelHogar usuario = new UsuarioDelHogar(
                1, "Kevin Galeas", "kevin@mail.com", "0991234567",
                "Quito Norte", "pass1234", "Activo");
        Recolector recolector = new Recolector(
                2, "Luis Hamilton", "luis@recolector.com", "0987654321",
                "Ruta Norte", "rec12345", "Activo", "Zona Norte");

        LugarDeAcopio lugar1 = new LugarDeAcopio(
                1, "Punto Eco Norte", "Av. Amazonas y Naciones Unidas",
                "08:00 - 17:00", "Plástico, Vidrio, Papel", "Activo");
        LugarDeAcopio lugarDuplicado = new LugarDeAcopio(
                1, "Punto Eco Norte", "Av. Amazonas y Naciones Unidas",
                "08:00 - 17:00", "Plástico, Vidrio, Papel", "Activo");

        GuiaDeReciclaje guia1 = new GuiaDeReciclaje(
                101, "Plástico", "Enjuagar y aplastar botellas PET.");
        ReporteDePuntoCritico reporte1 = new ReporteDePuntoCritico(
                10, "Esquina Norte", "Contenedor lleno", "evidencia_10.jpg", "Abierto", lugar1);
        EntregaDeReciclaje entrega1 = new EntregaDeReciclaje(
                1, "Plástico", 4.0, new Date(), "Botellas limpias", lugar1);

        // CRUD Usuarios (búsqueda por correo)
        System.out.println("Crear usuario hogar (true): " + gestor.crearUsuario(usuario));
        System.out.println("Crear recolector (true): " + gestor.crearUsuario(recolector));
        System.out.println("Buscar por correo (no null): " + (gestor.buscarUsuario("kevin@mail.com") != null));
        System.out.println("Iniciar sesión (no null): " + (gestor.iniciarSesion("kevin@mail.com", "pass1234") != null));

        UsuarioDelHogar usuarioEditado = new UsuarioDelHogar(
                1, "Kevin Galeas J.", "kevin@mail.com", "0991234567",
                "Quito Centro Norte", "pass1234", "Activo");
        System.out.println("Editar usuario por correo (true): " + gestor.editarUsuario("kevin@mail.com", usuarioEditado));

        // CRUD Lugares y Guías
        System.out.println("Crear lugar1 (true): " + gestor.crearLugarDeAcopio(lugar1));
        System.out.println("Crear lugar duplicado (false): " + gestor.crearLugarDeAcopio(lugarDuplicado));
        System.out.println("Crear guia1 (true): " + gestor.crearGuiaDeReciclaje(guia1));

        // Entregas y pago compuesto
        System.out.println("Crear entrega1 asociada a usuario (true): " + gestor.crearEntrega(usuarioEditado, entrega1));
        System.out.println("Pago de entrega1: $" + entrega1.consultarPago().getMontoDePago());

        // Flujo de reportes: Recolector levanta -> Gestor recopila -> UsuarioDelHogar visualiza
        System.out.println("Recolector levanta reporte1 (true): " + recolector.levantarReporte(reporte1));
        System.out.println("\nVisualización desde UsuarioDelHogar:\n" +
                usuarioEditado.visualizarReportes(gestor.obtenerTodosLosReportes()));

        // Eliminación por correo
        System.out.println("\nEliminar usuario por correo (true): " + gestor.eliminarUsuario("kevin@mail.com"));
        System.out.println("Buscar usuario eliminado (null): " + (gestor.buscarUsuario("kevin@mail.com") == null));

        System.out.println("\nResumen del gestor:\n" + gestor);
        System.out.println("------------------------------");
    }
}