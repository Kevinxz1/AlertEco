/*package test;

import Dominio.Administrador;

public class TestAdministrador {

    public void probarAdministrador() {
        Administrador admin = new Administrador(
                999,
                "Admin",
                "admin@mail.com",
                "0999999999",
                "Centro",
                "adminpass",
                "Activo",
                "Total"
        );
        Administrador adminDefecto = new Administrador();
        Administrador adminCopia = new Administrador(admin);

        System.out.println("TEST ADMINISTRADOR");
        System.out.println("ID: " + admin.getIdUsuario());
        System.out.println("Nombre: " + admin.getNombresYApellidos());
        System.out.println("Correo: " + admin.getCorreoElectronico());
        System.out.println("Estado: " + admin.getEstadoDeLaCuenta());
        System.out.println("Nivel de acceso: " + admin.getNivelAcceso());

        System.out.println("\n[HERENCIA Y toString() SOBREESCRITO]");
        System.out.println(admin);
        System.out.println("\nAdmin por defecto:\n" + adminDefecto);

        System.out.println("\n[EQUALS, HASHCODE Y SOBRECARGA POR REFERENCIA]");
        System.out.println("¿admin.equals(adminCopia)? (esperado true): " + admin.equals(adminCopia));
        System.out.println("¿admin.equals(adminDefecto)? (esperado false): " + admin.equals(adminDefecto));
        System.out.println("hashCode admin: " + admin.hashCode() + " | hashCode adminCopia: " + adminCopia.hashCode());
        System.out.println("Validar credenciales por referencia (esperado true): " + admin.validarCredenciales(adminCopia));

        admin.setNivelAcceso("Moderador");
        System.out.println("Nuevo nivel de acceso: " + admin.getNivelAcceso());
        System.out.println("------------------------------");
    }
}*/