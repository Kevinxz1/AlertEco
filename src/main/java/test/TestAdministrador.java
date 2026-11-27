package test;

import Dominio.Administrador;
import Dominio.GuiaDeReciclaje;
import Dominio.LugarDeAcopio;
import Dominio.ReporteDePuntoCritico;

import java.util.Date;

public class TestAdministrador {

    public void probarAdministrador() {
        Administrador admin = new Administrador(
                999,
                "Admin",
                "admin@mail.com",
                "0999999999",
                "Centro",
                "adminpass",
                "Activo"
        );
        Administrador adminDefecto = new Administrador();
        Administrador adminCopia = new Administrador(admin);

        System.out.println("TEST ADMINISTRADOR");
        System.out.println("ID: " + admin.getIdUsuario());
        System.out.println("Nombre: " + admin.getNombresYApellidos());
        System.out.println("Correo: " + admin.getCorreoElectronico());
        System.out.println("Estado: " + admin.getEstadoDeLaCuenta());

        System.out.println("[HERENCIA Y toString() SOBREESCRITO]");
        System.out.println(admin);
        System.out.println("Admin por defecto:\n" + adminDefecto);

        System.out.println("[EQUALS, HASHCODE Y SOBRECARGA POR REFERENCIA]");
        System.out.println("¿admin.equals(adminCopia)? (esperado true): " + admin.equals(adminCopia));
        System.out.println("¿admin.equals(adminDefecto)? (esperado false): " + admin.equals(adminDefecto));
        System.out.println("hashCode admin: " + admin.hashCode() + " | hashCode adminCopia: " + adminCopia.hashCode());
        System.out.println("Validar credenciales por referencia (esperado true): " + admin.validarCredenciales(adminCopia));

        System.out.println("[CRUD CREAR + VALIDACIÓN DE DUPLICADOS: LUGARES DE ACOPIO]");
        LugarDeAcopio lugar1 = new LugarDeAcopio(1, "Punto Eco Norte", "Av. Amazonas y Naciones Unidas",
                "08:00 - 17:00", "Plástico, Vidrio, Papel", "Disponible");
        LugarDeAcopio lugar2 = new LugarDeAcopio(2, "Punto Eco Centro", "Av. 10 de Agosto y Patria",
                "08:30 - 16:30", "Cartón, Vidrio", "Lleno");
        LugarDeAcopio lugarDuplicado = new LugarDeAcopio(1, "Punto Eco Norte", "Av. Amazonas y Naciones Unidas",
                "08:00 - 17:00", "Plástico, Vidrio, Papel", "Disponible");

        System.out.println("Crear lugar1 (true): " + admin.crearLugarDeAcopio(lugar1));
        System.out.println("Crear lugar2 (true): " + admin.crearLugarDeAcopio(lugar2));
        System.out.println("Crear lugarDuplicado (false): " + admin.crearLugarDeAcopio(lugarDuplicado));

        System.out.println("[CRUD CONSULTAR / LISTAR]");
        System.out.println(admin.consultarLugaresDeAcopio());

        System.out.println("[CRUD BUSCAR (POR REFERENCIA Y POR ÍNDICE)]");
        System.out.println("Buscar por referencia (lugarDuplicado):\n" + admin.buscarLugarDeAcopio(lugarDuplicado));
        System.out.println("Buscar por índice (1):\n" + admin.buscarLugarDeAcopio(1));

        System.out.println("[CRUD EDITAR (CON VALIDACIÓN DE DUPLICADOS)]");
        LugarDeAcopio lugarEditado = new LugarDeAcopio(3, "Punto Eco Sur", "Av. Maldonado y Morán Valverde",
                "09:00 - 18:00", "Plástico, Papel", "Disponible");
        System.out.println("Editar lugar2 con duplicado lugar1 (false): " + admin.editarLugarDeAcopio(lugar2, lugar1));
        System.out.println("Editar lugar2 por referencia a lugarEditado (true): " + admin.editarLugarDeAcopio(lugar2, lugarEditado));
        System.out.println(admin.consultarLugaresDeAcopio());

        System.out.println("[CRUD ELIMINAR (POR REFERENCIA)]");
        System.out.println("Eliminar lugar1 (true): " + admin.eliminarLugarDeAcopio(lugar1));
        System.out.println(admin.consultarLugaresDeAcopio());

        System.out.println("[CRUD GUÍAS Y REPORTES]");
        GuiaDeReciclaje guia1 = new GuiaDeReciclaje(101, "Plástico", "Enjuagar y aplastar botellas PET.");
        System.out.println("Crear guia1 (true): " + admin.crearGuiaPublicada(guia1));
        System.out.println("Crear guia1 duplicada (false): " + admin.crearGuiaPublicada(new GuiaDeReciclaje(guia1)));
        System.out.println(admin.consultarGuiasPublicadas());

        ReporteDePuntoCritico reporte1 = new ReporteDePuntoCritico(
                10, "Sector Centro Norte, esquina principal", "Acumulación de residuos en esquina",
                "evidencia_10.jpg", "Resuelto", "Limpieza completada por cuadrilla", new Date());
        System.out.println("Crear reporte1 (true): " + admin.crearReporteResuelto(reporte1));
        System.out.println(admin.consultarReportesResueltos());
    }
}