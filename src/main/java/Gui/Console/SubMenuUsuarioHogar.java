package Gui.Console;

import Dominio.EntregaDeReciclaje;
import Dominio.EstadoAcopio;
import Dominio.GestorReciclaje;
import Dominio.GuiaDeReciclaje;
import Dominio.LugarDeAcopio;
import Dominio.PagoDeReciclaje;
import Dominio.Recordatorio;
import Dominio.UsuarioDelHogar;
import Util.Validador;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Scanner;

public class SubMenuUsuarioHogar {

    private Scanner scanner;
    private Validador validador;
    private RegistroDatos registroDatos;
    private GestorReciclaje gestor;

    public SubMenuUsuarioHogar(Scanner scanner, Validador validador,
                               RegistroDatos registroDatos, GestorReciclaje gestor) {
        this.scanner = scanner;
        this.validador = validador;
        this.registroDatos = registroDatos;
        this.gestor = gestor;
    }

    public void menuUsuarioHogar(UsuarioDelHogar usuario) {
        int opcion;
        do {
            System.out.println("\nMENÚ USUARIO DEL HOGAR (" + usuario.getNombresYApellidos() + ")");
            System.out.println("1. Gestionar mi cuenta");
            System.out.println("2. Registrar entrega de reciclaje");
            System.out.println("3. Consultar mi historial de entregas");
            System.out.println("4. Consultar lugares de acopio y horarios");
            System.out.println("5. Consultar y buscar guías de reciclaje");
            System.out.println("6. Visualizar reporte de puntos críticos");
            System.out.println("7. Configurar recordatorios");
            System.out.println("8. Consultar historial de pagos");
            System.out.println("9. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    if (gestionarCuenta(usuario)) {
                        return;
                    }
                    break;
                case 2:
                    registrarEntrega(usuario);
                    break;
                case 3:
                    consultarMisEntregas(usuario);
                    break;
                case 4:
                    consultarLugaresDeAcopio();
                    break;
                case 5:
                    consultarGuias();
                    break;
                case 6:
                    System.out.println("\n" + gestor.notificar());
                    break;
                case 7:
                    gestionarRecordatorios(usuario);
                    break;
                case 8:
                    consultarMisPagos(usuario);
                    break;
                case 9:
                    System.out.println("Cerrando sesión de Usuario del Hogar...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 9);
    }

    private boolean gestionarCuenta(UsuarioDelHogar usuario) {
        System.out.println("\n--- GESTIÓN DE CUENTA ---");
        System.out.println("1. Consultar perfil");
        System.out.println("2. Actualizar datos");
        System.out.println("3. Eliminar cuenta");
        System.out.println("4. Volver");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                System.out.println("\n" + usuario);
                break;
            case 2:
                registroDatos.actualizarCuenta(usuario);
                break;
            case 3:
                System.out.print("¿Confirma que desea eliminar su cuenta? (S/N): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("S")) {
                    usuario.setEstadoDeLaCuenta("Inactivo");
                    gestor.eliminarUsuario(usuario.getCorreoElectronico());
                    System.out.println("Cuenta eliminada correctamente. Saliendo de la sesión...");
                    return true;
                }
                System.out.println("Operación cancelada. La cuenta continúa activa.");
                break;
            case 4:
                break;
            default:
                System.out.println("Opción inválida.");
        }
        return false;
    }

    private void registrarEntrega(UsuarioDelHogar usuario) {
        LugarDeAcopio[] lugares = gestor.getLugares();
        if (lugares.length == 0) {
            System.out.println("No existen lugares de acopio disponibles en este momento.");
            return;
        }

        System.out.println("\nREGISTRAR ENTREGA DE RECICLAJE");
        String material;
        do {
            System.out.print("Tipo de material (Plástico, Papel, Vidrio, Cartón): ");
            material = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(material, "Tipo de material"));

        String pesoTexto;
        do {
            System.out.print("Peso en kg: ");
            pesoTexto = scanner.nextLine().trim();
        } while (!validador.validarDecimalPositivo(pesoTexto));
        double peso = Double.parseDouble(pesoTexto.replace(",", "."));

        System.out.println("\nSeleccione el lugar de acopio destino:");
        for (int i = 0; i < lugares.length; i++) {
            System.out.println("[" + i + "] " + lugares[i].getNombreDelCentroDeAcopio()
                    + " - " + lugares[i].getDireccion() + " (" + lugares[i].getSector()
                    + " | " + lugares[i].getEstado() + ")");
        }
        System.out.print("Índice del lugar de acopio: ");
        int idxLugar = leerEntero();
        if (idxLugar < 0 || idxLugar >= lugares.length) {
            System.out.println("Error: Índice de lugar de acopio inválido.");
            return;
        }

        LugarDeAcopio destino = lugares[idxLugar];
        if (destino.getEstado() == EstadoAcopio.LLENO) {
            System.out.println("Error: El lugar de acopio seleccionado se encuentra LLENO.");
            return;
        }

        String obs;
        do {
            System.out.print("Observaciones: ");
            obs = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(obs, "Observaciones"));

        EntregaDeReciclaje nueva = new EntregaDeReciclaje(
                material, peso, new Date(), obs, usuario, destino
        );

        if (gestor.crearEntrega(nueva)) {
            System.out.println("Entrega registrada correctamente (ID: " + nueva.getIdEntrega() + ").");
            System.out.println("Pago generado automáticamente: $" + nueva.consultarPago().getMontoDePago());
        } else {
            System.out.println("No se pudo registrar la entrega.");
        }
    }

    private void consultarMisEntregas(UsuarioDelHogar usuario) {
        EntregaDeReciclaje[] entregas = gestor.getEntregas();
        boolean encontro = false;
        System.out.println("\nMIS ENTREGAS DE RECICLAJE:");
        for (int i = 0; i < entregas.length; i++) {
            if (entregas[i] != null && entregas[i].getCliente() != null
                    && entregas[i].getCliente().equals(usuario)) {
                System.out.println("\n[" + i + "] " + entregas[i]);
                encontro = true;
            }
        }
        if (!encontro) {
            System.out.println("Aún no tienes entregas de reciclaje registradas.");
        }
    }

    private void consultarMisPagos(UsuarioDelHogar usuario) {
        EntregaDeReciclaje[] entregas = gestor.getEntregas();
        double total = 0.0;
        boolean encontro = false;
        System.out.println("\nHISTORIAL DE PAGOS POR RECICLAJE:");
        for (EntregaDeReciclaje e : entregas) {
            if (e != null && e.getCliente() != null && e.getCliente().equals(usuario)
                    && e.consultarPago() != null) {
                PagoDeReciclaje pago = e.consultarPago();
                System.out.println("\n- Entrega #" + e.getIdEntrega() + " (" + e.getTipoDeMaterial()
                        + ", " + e.getPesoEnKg() + " kg)\n" + pago);
                total += pago.getMontoDePago();
                encontro = true;
            }
        }
        if (!encontro) {
            System.out.println("No existen pagos registrados todavía.");
        } else {
            System.out.printf("%nTotal acumulado: $%.2f%n", total);
        }
    }

    private void consultarLugaresDeAcopio() {
        LugarDeAcopio[] lugares = gestor.getLugares();
        if (lugares.length == 0) {
            System.out.println("No existen lugares de acopio registrados.");
            return;
        }
        System.out.print("Filtrar por sector, dirección o material (deje vacío para ver todos): ");
        String filtro = scanner.nextLine().trim().toLowerCase();

        boolean encontro = false;
        for (int i = 0; i < lugares.length; i++) {
            LugarDeAcopio l = lugares[i];
            if (filtro.isEmpty()
                    || l.getDireccion().toLowerCase().contains(filtro)
                    || l.getSector().toString().toLowerCase().contains(filtro)
                    || l.getMaterialesAceptados().toLowerCase().contains(filtro)
                    || l.getNombreDelCentroDeAcopio().toLowerCase().contains(filtro)) {
                System.out.println("\n[" + i + "] " + l);
                encontro = true;
            }
        }
        if (!encontro) {
            System.out.println("No se encontraron centros de acopio para ese filtro.");
        }
    }

    private void consultarGuias() {
        GuiaDeReciclaje[] guias = gestor.getGuias();
        if (guias.length == 0) {
            System.out.println("No existen guías de reciclaje publicadas.");
            return;
        }
        System.out.println("\nGUÍAS DE RECICLAJE");
        System.out.println("1. Listar todas las guías");
        System.out.println("2. Buscar guía por categoría (Plástico, Vidrio, Papel, Orgánico)");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        if (op == 1) {
            System.out.println("\n" + gestor.consultarGuiasDeReciclaje());
        } else if (op == 2) {
            System.out.print("Ingrese categoría a buscar: ");
            String cat = scanner.nextLine().trim();
            boolean encontro = false;
            for (GuiaDeReciclaje g : guias) {
                if (g != null && g.getCategoria().equalsIgnoreCase(cat)) {
                    System.out.println("\n" + g);
                    encontro = true;
                }
            }
            if (!encontro) {
                System.out.println("No se encontraron guías para la categoría '" + cat + "'.");
            }
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private void gestionarRecordatorios(UsuarioDelHogar usuario) {
        System.out.println("\n--- CONFIGURAR RECORDATORIOS ---");
        System.out.println("1. Crear recordatorio (H7.1)");
        System.out.println("2. Consultar recordatorios activos (H7.2)");
        System.out.println("3. Modificar recordatorio (H7.3)");
        System.out.println("4. Eliminar recordatorio (H7.3)");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                String titulo;
                do {
                    System.out.print("Título / actividad: ");
                    titulo = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(titulo, "Título"));

                LocalDateTime fecha;
                do {
                    System.out.print("Fecha y hora futura (dd/MM/yyyy HH:mm): ");
                    fecha = validador.parsearFechaFutura(scanner.nextLine());
                } while (fecha == null);

                System.out.print("Frecuencia (Única / Semanal): ");
                String frecuencia = scanner.nextLine().trim();
                if (frecuencia.isEmpty()) {
                    frecuencia = "Única";
                }

                Recordatorio rec = new Recordatorio(titulo, fecha, frecuencia);
                if (usuario.crearRecordatorio(rec)) {
                    System.out.println("Recordatorio programado correctamente.");
                    System.out.println(rec.notificar());
                }
                break;

            case 2:
                System.out.println("\n" + usuario.consultarRecordatorios());
                break;

            case 3:
                Recordatorio[] recordatorios = usuario.getRecordatorios();
                System.out.println("\n" + usuario.consultarRecordatorios());
                if (recordatorios.length == 0) {
                    return;
                }
                System.out.print("Índice del recordatorio a modificar: ");
                int idxEdit = leerEntero();
                if (idxEdit < 0 || idxEdit >= recordatorios.length) {
                    System.out.println("Índice inválido.");
                    return;
                }

                String nuevoTitulo;
                do {
                    System.out.print("Nuevo título: ");
                    nuevoTitulo = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevoTitulo, "Título"));

                LocalDateTime nuevaFecha;
                do {
                    System.out.print("Nueva fecha y hora futura (dd/MM/yyyy HH:mm): ");
                    nuevaFecha = validador.parsearFechaFutura(scanner.nextLine());
                } while (nuevaFecha == null);

                String nuevaFrec;
                do {
                    System.out.print("Nueva frecuencia: ");
                    nuevaFrec = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevaFrec, "Frecuencia"));

                Recordatorio editado = new Recordatorio(nuevoTitulo, nuevaFecha, nuevaFrec);
                if (usuario.editarRecordatorio(idxEdit, editado)) {
                    System.out.println("Recordatorio actualizado correctamente.");
                }
                break;

            case 4:
                System.out.println("\n" + usuario.consultarRecordatorios());
                if (usuario.getRecordatorios().length == 0) {
                    return;
                }
                System.out.print("Índice del recordatorio a eliminar: ");
                int idxDel = leerEntero();
                if (usuario.eliminarRecordatorio(idxDel)) {
                    System.out.println("Recordatorio eliminado correctamente.");
                } else {
                    System.out.println("Índice inválido.");
                }
                break;

            default:
                System.out.println("Opción inválida.");
        }
    }

    private int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}