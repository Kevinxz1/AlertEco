import Gui.Console.Menu;

/**
 * Punto de entrada principal del sistema de gestión de reciclaje Alert-Eco.
 */
public class Main {

    public static void main(String[] args) {
        mostrarBienvenida();

        Menu menuPrincipal = new Menu();
        menuPrincipal.iniciar();

        mostrarDespedida();
    }

    private static void mostrarBienvenida() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                    ALERT-ECO v1.0                    ║");
        System.out.println("║       Sistema Inteligente de Gestión de Reciclaje    ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║  Cuentas precargadas para demostración:              ║");
        System.out.println("║   • Hogar      : kevin@gmail.com   | Clave: 12345678 ║");
        System.out.println("║   • Recolector : carlos@gmail.com  | Clave: 12345678 ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }

    private static void mostrarDespedida() {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║     Gracias por usar Alert-Eco. ¡Hasta pronto!       ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }
}