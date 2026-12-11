package test;

import Dominio.LugarDeAcopio;
import Dominio.Recordatorio;
import Dominio.ReporteDePuntoCritico;
import Dominio.UsuarioDelHogar;
import java.time.LocalDateTime;

public class TestUsuarioDelHogar {

    public void probarUsuarioHogar() {
        UsuarioDelHogar usuario = new UsuarioDelHogar(
                1,
                "Kevin Galeas",
                "kevin@mail.com",
                "0991234567",
                "Quito Norte",
                "pass1234",
                "Activo"
        );

        Recordatorio recordatorio1 = new Recordatorio(
                1, "Sacar cartón", LocalDateTime.now().plusDays(2), "Semanal");
        Recordatorio recordatorioDuplicado = new Recordatorio(
                1, "Duplicado", LocalDateTime.now().plusDays(3), "Diaria");
        Recordatorio recordatorioEditado = new Recordatorio(
                1, "Sacar cartón y plástico", LocalDateTime.now().plusDays(4), "Quincenal");

        System.out.println("TEST USUARIO DEL HOGAR");
        System.out.println("ID: " + usuario.getIdUsuario());
        System.out.println("Nombre: " + usuario.getNombresYApellidos());
        System.out.println("Correo: " + usuario.getCorreoElectronico());
        System.out.println("Teléfono: " + usuario.getTelefonoDeContacto());
        System.out.println("Sector/Dirección: " + usuario.getSectorDireccion());
        System.out.println("Estado de cuenta: " + usuario.getEstadoDeLaCuenta());
        System.out.println("Credenciales válidas: " + usuario.validarCredenciales("kevin@mail.com", "pass1234"));

        System.out.println("\n[CRUD RECORDATORIOS]");
        System.out.println("Crear recordatorio1 (true): " + usuario.crearRecordatorio(recordatorio1));
        System.out.println("Crear recordatorio duplicado (false): " + usuario.crearRecordatorio(recordatorioDuplicado));
        System.out.println("Editar recordatorio índice 0 (true): " + usuario.editarRecordatorio(0, recordatorioEditado));
        System.out.println("\n" + usuario.consultarRecordatorios());

        // Dependencia: visualizar reportes activos
        LugarDeAcopio lugar = new LugarDeAcopio();
        ReporteDePuntoCritico[] reportes = {
                new ReporteDePuntoCritico(1, "Av. Amazonas", "Contenedor lleno", "foto1.jpg", "Abierto", lugar),
                new ReporteDePuntoCritico(2, "Av. Shyris", "Ya limpiado", "foto2.jpg", "Resuelto", lugar)
        };
        System.out.println("\n[VISUALIZAR REPORTES ACTIVOS]");
        System.out.println(usuario.visualizarReportes(reportes));

        System.out.println("\nEliminar recordatorio índice 0 (true): " + usuario.eliminarRecordatorio(0));

        usuario.setSectorDireccion("Quito Centro Norte");
        System.out.println("\nNueva dirección: " + usuario.getSectorDireccion());
        System.out.println("\nDetalle completo:\n" + usuario);
        System.out.println("------------------------------");
    }
}