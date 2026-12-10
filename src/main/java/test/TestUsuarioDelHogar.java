package test;

import Dominio.Recordatorio;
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
        System.out.println("Crear recordatorio1 duplicado (false): " + usuario.crearRecordatorio(new Recordatorio(recordatorio1)));
        System.out.println("\n" + usuario.consultarRecordatorios());

        usuario.setSectorDireccion("Quito Centro Norte");
        System.out.println("\nNueva dirección: " + usuario.getSectorDireccion());

        usuario.eliminarCuenta();
        System.out.println("Estado tras eliminarCuenta(): " + usuario.getEstadoDeLaCuenta());

        System.out.println("\nDetalle completo:\n" + usuario);
        System.out.println("------------------------------");
    }
}