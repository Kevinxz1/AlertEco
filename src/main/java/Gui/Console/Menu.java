package Gui.Console;

import Dominio.Administrador;
import Dominio.GestorReciclaje;
import Dominio.GuiaDeReciclaje;
import Dominio.LugarDeAcopio;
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
    private SubMenuAdministrador menuAdministrador;
    private SubMenuRecolector menuRecolector;

    private int siguienteIdUsuario = 2;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.validador = new Validador();
        this.gestor = new GestorReciclaje();
        this.registroDatos = new RegistroDatos(scanner, validador);

        inicializarDatosDePrueba();

        this.menuHogar = new SubMenuUsuarioHogar(scanner, validador, registroDatos, gestor);
        this.menuAdministrador = new SubMenuAdministrador(scanner, validador, registroDatos, gestor);
        this.menuRecolector = new SubMenuRecolector(scanner, gestor);
    }

    private void inicializarDatosDePrueba() {
        Administrador admin = new Administrador(
                100, "Admin Principal", "admin@mail.com",
                "0999999999", "Centro Norte", "admin123", "Activo", "Total"
        );
        Recolector recolector = new Recolector(
                200, "Luis Hamilton", "recolector@mail.com",
                "0987654321", "Quito Norte", "recol123", "Activo", "Zona Norte"
        );
        UsuarioDelHogar hogarInicial = new UsuarioDelHogar(
                1, "Kevin Galeas", "kevin@mail.com",
                "0991234567", "Quito Norte", "pass1234", "Activo"
        );

        gestor.crearUsuario(admin);
        gestor.crearUsuario(recolector);
        gestor.crearUsuario(hogarInicial);

        gestor.crearLugarDeAcopio(new LugarDeAcopio(
                1, "Punto Eco Norte", "Av. Amazonas y Naciones Unidas",
                "Lunes a Sábado 08:00 - 17:00", "Plástico, Vidrio, Papel", "Activo"
        ));
        gestor.crearLugarDeAcopio(new LugarDeAcopio(
                2, "Punto Eco Sur", "Av. Maldonado y Morán Valverde",
                "Lunes a Viernes 09:00 - 18:00", "Cartón, Plástico, Vidrio", "Activo"
        ));
        gestor.crearGuiaDeReciclaje(new GuiaDeReciclaje(
                1, "Plástico", "Botellas PET: enjuagar, aplastar y retirar la tapa."
        ));
        gestor.crearGuiaDeReciclaje(new GuiaDeReciclaje(
                2, "Papel", "Cartón y papel: mantener limpios, secos y doblados."
        ));
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\noooooooooooooooooooooooooooooooooooo");
            System.out.println("        SISTEMA ALERT-ECO");
            System.out.println("oooooooooooooooooooooooooooooooooooooo");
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
                    UsuarioDelHogar nuevo = registroDatos.registrarUsuarioHogar(siguienteIdUsuario, gestor);
                    if (nuevo != null && gestor.crearUsuario(nuevo)) {
                        siguienteIdUsuario++;
                    }
                    break;
                case 3:
                    System.out.println("Saliendo del sistema AlertEco");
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

        if (autenticado instanceof Administrador) {
            menuAdministrador.menuAdministrador((Administrador) autenticado);
        } else if (autenticado instanceof Recolector) {
            menuRecolector.menuRecolector((Recolector) autenticado);
        } else if (autenticado instanceof UsuarioDelHogar) {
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