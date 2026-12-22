package test;

import Dominio.Recordatorio;
import Dominio.UsuarioDelHogar;
import java.time.LocalDateTime;

public class TestUsuarioDelHogar {

    public void probarUsuarioHogar() {
        UsuarioDelHogar usuario = new UsuarioDelHogar(
                "Kevin Galeas",
                "kevin@mail.com",
                "0991234567",
                "Quito Norte",
                "pass1234",
                "Activo"
        );

        Recordatorio recordatorio1 = new Recordatorio(
                "Sacar cartón", LocalDateTime.now().plusDays(2), "Semanal");
        Recordatorio recordatorioEditado = new Recordatorio(
                "Sacar cartón y plástico", LocalDateTime.now().plusDays(4), "Quincenal");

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
        System.out.println("Crear recordatorio duplicado (false): " + usuario.crearRecordatorio(recordatorio1));
        System.out.println("Editar recordatorio índice 0 (true): " + usuario.editarRecordatorio(0, recordatorioEditado));
        System.out.println("\n" + usuario.consultarRecordatorios());

        System.out.println("\nEliminar recordatorio índice 0 (true): " + usuario.eliminarRecordatorio(0));

        usuario.setSectorDireccion("Quito Centro Norte");
        System.out.println("\nNueva dirección: " + usuario.getSectorDireccion());
        System.out.println("\nDetalle completo:\n" + usuario);
        System.out.println("------------------------------");
    }
}