package Gui.Console;

import Dominio.Usuario;
import Dominio.UsuarioDelHogar;
import Util.Validador;

import java.util.Scanner;

public class RegistroDatos {

    private Scanner scanner;
    private Validador validador;

    public RegistroDatos(Scanner scanner, Validador validador) {
        this.scanner = scanner;
        this.validador = validador;
    }

    public UsuarioDelHogar registrarUsuarioHogar(int idAsignado, UsuarioDelHogar[] existentes,
                                                 String correoAdmin, String correoRecolector) {
        System.out.println("------------------------------------");
        System.out.println("REGISTRO DEL NUEVO USUARIO DEL HOGAR");
        System.out.println("------------------------------------");

        String nombreCompleto;
        do {
            System.out.print("Nombres y Apellidos (Ej: Kevin Galeas): ");
            nombreCompleto = scanner.nextLine().trim();
        } while (!validador.validarNombre(nombreCompleto));

        String correo;
        boolean correoDisponible;
        do {
            System.out.print("Correo electrónico: ");
            correo = scanner.nextLine().trim();
            correoDisponible = validador.validarCorreo(correo);
            if (correoDisponible && existeCorreo(correo, existentes, correoAdmin, correoRecolector)) {
                System.out.println("Error: Ese correo ya se encuentra registrado.");
                correoDisponible = false;
            }
        } while (!correoDisponible);

        String telefono;
        do {
            System.out.print("Teléfono de contacto: ");
            telefono = scanner.nextLine().trim();
        } while (!validador.validarSoloNumeros(telefono));

        String sector;
        do {
            System.out.print("Sector o dirección: ");
            sector = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(sector, "Sector o dirección"));

        String contrasenia;
        do {
            System.out.print("Contraseña (8 a 16 caracteres): ");
            contrasenia = scanner.nextLine();
        } while (!validador.validarContrasenia(contrasenia));

        UsuarioDelHogar nuevoUsuario = new UsuarioDelHogar(
                idAsignado, nombreCompleto, correo, telefono, sector, contrasenia, "Activo"
        );

        System.out.println("Registro completado con éxito. Bienvenido/a, " + nuevoUsuario.getNombresYApellidos() + ".");
        return nuevoUsuario;
    }

    public void actualizarCuenta(Usuario usuario) {
        if (usuario == null) {
            return;
        }
        System.out.println(" ACTUALIZAR DATOS DE LA CUENTA");

        String telefono;
        do {
            System.out.print("Nuevo teléfono de contacto: ");
            telefono = scanner.nextLine().trim();
        } while (!validador.validarSoloNumeros(telefono));

        String sector;
        do {
            System.out.print("Nuevo sector o dirección: ");
            sector = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(sector, "Sector o dirección"));

        String contrasenia;
        do {
            System.out.print("Nueva contraseña (8 a 16 caracteres): ");
            contrasenia = scanner.nextLine();
        } while (!validador.validarContrasenia(contrasenia));

        usuario.setTelefonoDeContacto(telefono);
        usuario.setSectorDireccion(sector);
        usuario.setContrasena(contrasenia);
        System.out.println("Datos de cuenta actualizados correctamente.");
    }

    private boolean existeCorreo(String correo, UsuarioDelHogar[] existentes,
                                 String correoAdmin, String correoRecolector) {
        if (correo.equalsIgnoreCase(correoAdmin) || correo.equalsIgnoreCase(correoRecolector)) {
            return true;
        }
        if (existentes != null) {
            for (UsuarioDelHogar u : existentes) {
                if (u != null && u.getCorreoElectronico().equalsIgnoreCase(correo)) {
                    return true;
                }
            }
        }
        return false;
    }
}