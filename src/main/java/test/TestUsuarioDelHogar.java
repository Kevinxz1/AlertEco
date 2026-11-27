package test;

import Dominio.EntregaDeReciclaje;
import Dominio.PagoDeReciclaje;
import Dominio.Recordatorio;
import Dominio.ReporteDePuntoCritico;
import Dominio.UsuarioDelHogar;

import java.time.LocalDateTime;
import java.util.Date;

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

        EntregaDeReciclaje entrega1 = new EntregaDeReciclaje(1, "Plástico", 3.5, new Date(), "Botellas PET");
        ReporteDePuntoCritico reporte1 = new ReporteDePuntoCritico(
                1, "Parque La Carolina", "Contenedor lleno en parque", "foto_parque.jpg");
        Recordatorio recordatorio1 = new Recordatorio(
                1, "Sacar cartón", LocalDateTime.of(2026, 11, 21, 7, 0), "Semanal");
        PagoDeReciclaje pago1 = new PagoDeReciclaje(1, 8.50, new Date(), "Pagado");

        System.out.println("TEST USUARIO DEL HOGAR");
        System.out.println("ID: " + usuario.getIdUsuario());
        System.out.println("Nombre: " + usuario.getNombresYApellidos());
        System.out.println("Correo: " + usuario.getCorreoElectronico());
        System.out.println("Teléfono: " + usuario.getTelefonoDeContacto());
        System.out.println("Sector/Dirección: " + usuario.getSectorDireccion());
        System.out.println("Estado de cuenta: " + usuario.getEstadoDeLaCuenta());
        System.out.println("Credenciales válidas: " + usuario.validarCredenciales("kevin@mail.com", "pass1234"));

        System.out.println("\n[CRUD USUARIO DEL HOGAR]");
        System.out.println("Crear entrega1 (true): " + usuario.crearEntregaRegistrada(entrega1));
        System.out.println("Crear entrega1 duplicada (false): " + usuario.crearEntregaRegistrada(new EntregaDeReciclaje(entrega1)));
        System.out.println("Crear reporte1 (true): " + usuario.crearReporteCreado(reporte1));
        System.out.println("Crear recordatorio1 (true): " + usuario.crearRecordatorio(recordatorio1));
        System.out.println("Crear pago1 (true): " + usuario.crearPagoRecibido(pago1));

        System.out.println("\n" + usuario.consultarEntregasRegistradas());
        System.out.println("\n" + usuario.consultarReportesCreados());
        System.out.println("\n" + usuario.consultarRecordatorios());
        System.out.println("\n" + usuario.consultarPagosRecibidos());

        usuario.setSectorDireccion("Quito Centro Norte");
        System.out.println("\nNueva dirección: " + usuario.getSectorDireccion());

        usuario.eliminarCuenta();
        System.out.println("Estado tras eliminarCuenta(): " + usuario.getEstadoDeLaCuenta());

        System.out.println("\nDetalle completo:\n" + usuario);
        System.out.println("------------------------------");
    }
}