package Gui.Console;

import Dominio.EntregaDeReciclaje;
import Dominio.PagoDeReciclaje;
import Dominio.Recolector;
import Dominio.UsuarioDelHogar;

import java.util.Date;
import java.util.Scanner;

public class SubMenuRecolector {

    private Scanner scanner;
    private Recolector recolector;
    private int siguienteIdPago = 2;

    public SubMenuRecolector(Scanner scanner, Recolector recolector) {
        this.scanner = scanner;
        this.recolector = recolector;
    }

    public void menuRecolector(UsuarioDelHogar[] usuariosHogar) {
        int opcion;
        do {
            System.out.println("MENÚ RECOLECTOR (" + recolector.getNombresYApellidos() + "");
            System.out.println("1. Consultar entregas pendientes de validación ");
            System.out.println("2. Validar o rechazar entrega de reciclaje ");
            System.out.println("3. Consultar historial de entregas validadas ");
            System.out.println("4. Consultar mi perfil");
            System.out.println("5. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    listarEntregasPendientes(usuariosHogar);
                    break;
                case 2:
                    validarORechazarEntrega(usuariosHogar);
                    break;
                case 3:
                    System.out.println("\n" + recolector.consultarEntregasValidadas());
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

    private void listarEntregasPendientes(UsuarioDelHogar[] usuariosHogar) {
        boolean hayPendientes = false;
        System.out.println("ENTREGAS PENDIENTES");
        for (UsuarioDelHogar u : usuariosHogar) {
            if (u == null) {
                continue;
            }
            for (EntregaDeReciclaje e : u.getEntregasRegistradas()) {
                if (e != null && "Pendiente".equalsIgnoreCase(e.getEstado())) {
                    System.out.println("\nHogar: " + u.getNombresYApellidos());
                    System.out.println(e);
                    hayPendientes = true;
                }
            }
        }
        if (!hayPendientes) {
            System.out.println("No hay entregas pendientes por validar.");
        }
    }

    private void validarORechazarEntrega(UsuarioDelHogar[] usuariosHogar) {
        listarEntregasPendientes(usuariosHogar);
        System.out.print("\nIngrese el ID de la entrega a gestionar: ");
        int idEntrega = leerEntero();

        for (UsuarioDelHogar u : usuariosHogar) {
            if (u == null) {
                continue;
            }
            for (EntregaDeReciclaje e : u.getEntregasRegistradas()) {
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
                        e.setEstado("Validada");
                        recolector.crearEntregaValidada(e);

                        double monto = calcularMonto(e.getTipoDeMaterial(), e.getPesoOCantidadAproximada());
                        PagoDeReciclaje pago = new PagoDeReciclaje(siguienteIdPago++, monto, new Date(), "Pendiente");
                        pago.generarPago();
                        e.setPagoDeReciclaje(pago);
                        u.crearPagoRecibido(pago);

                        System.out.println("Entrega #" + idEntrega + " validada. Pago acreditado al hogar por $" + monto + ".");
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
        }
        System.out.println("No se encontró ninguna entrega con ID " + idEntrega + ".");
    }

    private double calcularMonto(String material, double pesoKg) {
        double tarifa;
        switch (material.trim().toLowerCase()) {
            case "plástico":
            case "plastico":
                tarifa = 0.50;
                break;
            case "vidrio":
                tarifa = 0.30;
                break;
            case "papel":
            case "cartón":
            case "carton":
                tarifa = 0.25;
                break;
            default:
                tarifa = 0.20;
                break;
        }
        return Math.round(pesoKg * tarifa * 100.0) / 100.0;
    }

    private int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}