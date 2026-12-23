package Gui.Console;

import Dominio.GestorReciclaje;
import Dominio.Recolector;
import Dominio.Usuario;
import Dominio.UsuarioDelHogar;
import Util.Validador;

import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private Validador validador;
    private GestorReciclaje gestor;
    private RegistroDatos registroDatos;
    private SubMenuUsuarioHogar menuHogar;
    private SubMenuRecolector menuRecolector;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.validador = new Validador();
        this.gestor = new GestorReciclaje();
        this.gestor.inicializar();
        this.registroDatos = new RegistroDatos(scanner, validador);

        this.menuHogar = new SubMenuUsuarioHogar(scanner, validador, registroDatos, gestor);
        this.menuRecolector = new SubMenuRecolector(scanner, validador, registroDatos, gestor);
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n════════════════════════════════════════");
            System.out.println("           SISTEMA ALERT-ECO");
            System.out.println("════════════════════════════════════════");
            System.out.println("1. Iniciar sesión (H1)");
            System.out.println("2. Registrar cuenta de Usuario del Hogar");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerOpcionValida();

            switch (opcion) {
                case 1:
                    iniciarSesion();
                    break;
                case 2:
                    UsuarioDelHogar nuevo = registroDatos.registrarUsuarioHogar(gestor);
                    if (nuevo != null) {
                        gestor.crearUsuario(nuevo);
                    }
                    break;
                case 3:
                    System.out.println("Saliendo del sistema AlertEco...");
                    break;
                default:
                    System.out.println("Opción incorrecta. Intente de nuevo.");
            }
        } while (opcion != 3);
    }

    private void iniciarSesion() {
        System.out.println("\n--- INICIO DE SESIÓN (H1) ---");
        System.out.print("Correo electrónico: ");
        String correo = scanner.nextLine().trim();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();

        Usuario autenticado = gestor.iniciarSesion(correo, contrasena);
        if (autenticado == null) {
            System.out.println("Credenciales inválidas. Verifique su correo y contraseña.");
            return;
        }

        if ("Inactivo".equalsIgnoreCase(autenticado.getEstadoDeLaCuenta())) {
            System.out.println("Error: Esta cuenta se encuentra desactivada.");
            return;
        }

        if (autenticado.obtenerRol().equals("Recolector")) {
            menuRecolector.menuRecolector((Recolector) autenticado);
        } else if (autenticado.obtenerRol().equals("Usuario del Hogar")) {
            menuHogar.menuUsuarioHogar((UsuarioDelHogar) autenticado);
        }
    }

    private int leerOpcionValida() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número entero.");
            return -1;
        }
    }
}