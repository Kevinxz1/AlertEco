package Gui.Console;

import Dominio.EntregaDeReciclaje;
import Dominio.GestorReciclaje;
import Dominio.PagoDeReciclaje;
import Dominio.Recolector;

import java.util.Date;
import java.util.Scanner;

public class SubMenuRecolector {

    private Scanner scanner;
    private GestorReciclaje gestor;
    private int siguienteIdPago = 2;

    public SubMenuRecolector(Scanner scanner, GestorReciclaje gestor) {
        this.scanner = scanner;
        this.gestor = gestor;
    }

    public void menuRecolector(Recolector recolector) {
        int opcion;
        do {
            System.out.println("\nMENÚ RECOLECTOR (" + recolector.getNombresYApellidos() + ")");
            System.out.println("1. Consultar entregas pendientes de validación");
            System.out.println("2. Validar o rechazar entrega de reciclaje");
            System.out.println("3. Consultar historial de entregas validadas");
            System.out.println("4. Consultar mi perfil");
            System.out.println("5. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    listarEntregasPendientes();
                    break;
                case 2:
                    validarORechazarEntrega();
                    break;
                case 3:
                    listarEntregasValidadas();
                    break;
                case 4:
                    System.out.println("\n" + recolector.consultarCuenta());
                    break;
                case 5:
                    System.out.println("Cerrando sesión de Recolector...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
    }

    private void listarEntregasPendientes() {
        boolean hayPendientes = false;
        System.out.println("\nENTREGAS PENDIENTES");
        for (EntregaDeReciclaje e : gestor.getEntregas()) {
            if (e != null && "Pendiente".equalsIgnoreCase(e.getEstado())) {
                System.out.println("\n" + e);
                hayPendientes = true;
            }
        }
        if (!hayPendientes) {
            System.out.println("No hay entregas pendientes por validar.");
        }
    }

    private void listarEntregasValidadas() {
        boolean hayValidadas = false;
        System.out.println("\nENTREGAS VALIDADAS");
        for (EntregaDeReciclaje e : gestor.getEntregas()) {
            if (e != null && "Validada".equalsIgnoreCase(e.getEstado())) {
                System.out.println("\n" + e);
                hayValidadas = true;
            }
        }
        if (!hayValidadas) {
            System.out.println("No existen entregas validadas registradas.");
        }
    }

    private void validarORechazarEntrega() {
        listarEntregasPendientes();
        System.out.print("\nIngrese el ID de la entrega a gestionar: ");
        int idEntrega = leerEntero();

        for (EntregaDeReciclaje e : gestor.getEntregas()) {
            if (e != null && e.getIdEntrega() == idEntrega) {
                if (!"Pendiente".equalsIgnoreCase(e.getEstado())) {
                    System.out.println("Esa entrega ya fue procesada (Estado: " + e.getEstado() + ").");
                    return;
                }

                System.out.println("1. Validar entrega (genera pago automático)");
                System.out.println("2. Rechazar entrega");
                System.out.print("Decisión: ");
                int decision = leerEntero();

                if (decision == 1) {
                    System.out.print("Observaciones de validación (opcional): ");
                    String obs = scanner.nextLine().trim();
                    if (!obs.isEmpty()) {
                        e.setObservaciones(obs);
                    }
                    gestor.validarEntrega(e);

                    PagoDeReciclaje pago = new PagoDeReciclaje(siguienteIdPago++, 1.0, new Date(), "Pendiente");
                    if (gestor.procesarPago(e, pago)) {
                        System.out.println("Entrega #" + idEntrega + " validada. Pago acreditado por $" + pago.getMontoDePago() + ".");
                    }
                } else if (decision == 2) {
                    System.out.print("Motivo de rechazo: ");
                    String motivo = scanner.nextLine().trim();
                    if (motivo.isEmpty()) {
                        motivo = "Material contaminado o no conforme";
                    }
                    e.setEstado("Rechazada");
                    e.setObservaciones(motivo);
                    System.out.println("Entrega #" + idEntrega + " marcada como 'Rechazada'.");
                } else {
                    System.out.println("Opción inválida.");
                }
                return;
            }
        }
        System.out.println("No se encontró ninguna entrega con ID " + idEntrega + ".");
    }

    private int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}