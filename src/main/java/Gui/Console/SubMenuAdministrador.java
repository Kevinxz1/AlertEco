package Gui.Console;

import Dominio.Administrador;
import Dominio.GestorReciclaje;
import Dominio.GuiaDeReciclaje;
import Dominio.LugarDeAcopio;
import Dominio.ReporteDePuntoCritico;
import Dominio.Usuario;
import Dominio.UsuarioDelHogar;
import Util.Validador;

import java.util.Scanner;

public class SubMenuAdministrador {

    private Scanner scanner;
    private Validador validador;
    private RegistroDatos registroDatos;
    private GestorReciclaje gestor;
    private int siguienteIdLugar = 3;
    private int siguienteIdGuia = 3;

    public SubMenuAdministrador(Scanner scanner, Validador validador,
                                RegistroDatos registroDatos, GestorReciclaje gestor) {
        this.scanner = scanner;
        this.validador = validador;
        this.registroDatos = registroDatos;
        this.gestor = gestor;
    }

    public void menuAdministrador(Administrador admin) {
        int opcion;
        do {
            System.out.println("\n====== MENÚ ADMINISTRADOR (" + admin.getNombresYApellidos() + ") ======");
            System.out.println("1. Gestionar cuentas de usuario (H2)");
            System.out.println("2. Gestionar lugares de acopio (H4)");
            System.out.println("3. Gestionar guías de reciclaje (H5)");
            System.out.println("4. Gestionar y resolver puntos críticos (H6)");
            System.out.println("5. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    gestionarCuentas(admin);
                    break;
                case 2:
                    gestionarLugaresDeAcopio();
                    break;
                case 3:
                    gestionarGuiasDeReciclaje();
                    break;
                case 4:
                    gestionarPuntosCriticos();
                    break;
                case 5:
                    System.out.println("Cerrando sesión de Administrador...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
    }

    private void gestionarCuentas(Administrador admin) {
        System.out.println("\n--- GESTIÓN DE CUENTAS ---");
        System.out.println("1. Consultar mi cuenta de administrador");
        System.out.println("2. Actualizar mi cuenta");
        System.out.println("3. Listar usuarios del hogar registrados");
        System.out.println("4. Desactivar cuenta de un usuario del hogar");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                System.out.println("\n" + admin.consultarCuenta());
                break;
            case 2:
                registroDatos.actualizarCuenta(admin);
                break;
            case 3:
                boolean hayUsuarios = false;
                for (Usuario u : gestor.getUsuarios()) {
                    if (u instanceof UsuarioDelHogar) {
                        System.out.println("\n" + u.consultarCuenta());
                        hayUsuarios = true;
                    }
                }
                if (!hayUsuarios) {
                    System.out.println("No hay usuarios del hogar registrados.");
                }
                break;
            case 4:
                System.out.print("Ingrese el ID del usuario del hogar a desactivar: ");
                int idBuscado = leerEntero();
                for (Usuario u : gestor.getUsuarios()) {
                    if (u instanceof UsuarioDelHogar && u.getIdUsuario() == idBuscado) {
                        System.out.print("¿Confirmar baja del usuario " + u.getNombresYApellidos() + "? (S/N): ");
                        if (scanner.nextLine().trim().equalsIgnoreCase("S")) {
                            u.eliminarCuenta();
                            System.out.println("Cuenta desactivada correctamente.");
                        } else {
                            System.out.println("Operación cancelada.");
                        }
                        return;
                    }
                }
                System.out.println("No se encontró un usuario del hogar con ese ID.");
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private void gestionarLugaresDeAcopio() {
        System.out.println("GESTIONAR LUGARES DE ACOPIO");
        System.out.println("\n1. Registrar lugar de acopio");
        System.out.println("2. Actualizar lugar de acopio");
        System.out.println("3. Consultar lugares de acopio");
        System.out.println("4. Eliminar lugar de acopio");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                String nombre;
                do {
                    System.out.print("Nombre del centro de acopio: ");
                    nombre = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nombre, "Nombre del centro"));

                String direccion;
                do {
                    System.out.print("Dirección / sector: ");
                    direccion = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(direccion, "Dirección / sector"));

                String horario;
                do {
                    System.out.print("Horario de atención: ");
                    horario = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(horario, "Horario"));

                String materiales;
                do {
                    System.out.print("Materiales aceptados: ");
                    materiales = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(materiales, "Materiales"));

                LugarDeAcopio nuevo = new LugarDeAcopio(
                        siguienteIdLugar++, nombre, direccion, horario, materiales, "Activo"
                );
                if (gestor.crearLugarDeAcopio(nuevo)) {
                    System.out.println("Lugar de acopio registrado correctamente.");
                }
                break;

            case 2:
                System.out.println("\n" + gestor.consultarLugaresDeAcopio());
                if (gestor.getLugaresDeAcopio().length == 0) {
                    return;
                }
                System.out.print("Índice del lugar a actualizar: ");
                int idxEdit = leerEntero();
                LugarDeAcopio actual = gestor.buscarLugarDeAcopio(idxEdit);
                if (actual == null) {
                    System.out.println("Índice inválido.");
                    return;
                }
                String nNombre;
                do {
                    System.out.print("Nuevo nombre: ");
                    nNombre = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nNombre, "Nombre"));

                String nDir;
                do {
                    System.out.print("Nueva dirección / sector: ");
                    nDir = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nDir, "Dirección"));

                String nHorario;
                do {
                    System.out.print("Nuevo horario: ");
                    nHorario = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nHorario, "Horario"));

                String nMat;
                do {
                    System.out.print("Nuevos materiales aceptados: ");
                    nMat = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nMat, "Materiales"));

                String nEstado;
                do {
                    System.out.print("Estado (Activo / Inactivo / Lleno): ");
                    nEstado = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nEstado, "Estado"));

                LugarDeAcopio editado = new LugarDeAcopio(
                        actual.getIdDelLugar(), nNombre, nDir, nHorario, nMat, nEstado, actual.getReportes()
                );
                if (gestor.editarLugarDeAcopio(idxEdit, editado)) {
                    System.out.println("Lugar actualizado correctamente.");
                }
                break;

            case 3:
                System.out.println("\n" + gestor.consultarLugaresDeAcopio());
                break;

            case 4:
                System.out.println("\n" + gestor.consultarLugaresDeAcopio());
                if (gestor.getLugaresDeAcopio().length == 0) {
                    return;
                }
                System.out.print("Índice del lugar a eliminar: ");
                int idxDel = leerEntero();
                if (gestor.buscarLugarDeAcopio(idxDel) == null) {
                    System.out.println("Índice inválido.");
                    return;
                }
                System.out.print("¿Confirma la eliminación del lugar? (S/N): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("S")) {
                    gestor.eliminarLugarDeAcopio(idxDel);
                    System.out.println("Lugar eliminado correctamente.");
                } else {
                    System.out.println("Operación cancelada.");
                }
                break;

            default:
                System.out.println("Opción inválida.");
        }
    }

    private void gestionarGuiasDeReciclaje() {
        System.out.println("\nGESTIONAR GUÍAS DE RECICLAJE");
        System.out.println("1. Publicar nueva guía (H5.1)");
        System.out.println("2. Actualizar guía existente (H5.1)");
        System.out.println("3. Consultar guías publicadas");
        System.out.println("4. Eliminar guía");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                String categoria;
                do {
                    System.out.print("Categoría (Plástico, Vidrio, Papel, Orgánico): ");
                    categoria = scanner.nextLine().trim();
                } while (!validador.validarCategoriaGuia(categoria));

                String instrucciones;
                do {
                    System.out.print("Título e instrucciones: ");
                    instrucciones = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(instrucciones, "Título e instrucciones"));

                GuiaDeReciclaje guia = new GuiaDeReciclaje(siguienteIdGuia++, categoria, instrucciones);
                if (gestor.crearGuiaDeReciclaje(guia)) {
                    System.out.println("Guía publicada correctamente.");
                }
                break;

            case 2:
                System.out.println("\n" + gestor.consultarGuiasDeReciclaje());
                if (gestor.getGuiasDeReciclaje().length == 0) {
                    return;
                }
                System.out.print("Índice de la guía a actualizar: ");
                int idxEdit = leerEntero();
                GuiaDeReciclaje actual = gestor.buscarGuiaDeReciclaje(idxEdit);
                if (actual == null) {
                    System.out.println("Índice inválido.");
                    return;
                }
                String nCat;
                do {
                    System.out.print("Nueva categoría (Plástico, Vidrio, Papel, Orgánico): ");
                    nCat = scanner.nextLine().trim();
                } while (!validador.validarCategoriaGuia(nCat));

                String nInst;
                do {
                    System.out.print("Nuevo título e instrucciones: ");
                    nInst = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nInst, "Título e instrucciones"));

                GuiaDeReciclaje editada = new GuiaDeReciclaje(actual.getIdDeGuia(), nCat, nInst);
                if (gestor.editarGuiaDeReciclaje(idxEdit, editada)) {
                    System.out.println("Guía actualizada correctamente.");
                }
                break;

            case 3:
                System.out.println("\n" + gestor.consultarGuiasDeReciclaje());
                break;

            case 4:
                System.out.println("\n" + gestor.consultarGuiasDeReciclaje());
                if (gestor.getGuiasDeReciclaje().length == 0) {
                    return;
                }
                System.out.print("Índice de la guía a eliminar: ");
                int idxDel = leerEntero();
                if (gestor.eliminarGuiaDeReciclaje(idxDel)) {
                    System.out.println("Guía eliminada correctamente.");
                } else {
                    System.out.println("Índice inválido.");
                }
                break;

            default:
                System.out.println("Opción inválida.");
        }
    }

    private void gestionarPuntosCriticos() {
        System.out.println("\nGESTIONAR PUNTOS CRÍTICOS");
        System.out.println("1. Consultar reportes ciudadanos por lugar de acopio (H6.2)");
        System.out.println("2. Resolver / cerrar reporte por ID (H6.3)");
        System.out.println("3. Consultar historial de reportes resueltos");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                boolean hayReportes = false;
                for (LugarDeAcopio l : gestor.getLugaresDeAcopio()) {
                    if (l != null && l.getReportes().length > 0) {
                        System.out.println("\n" + l.consultarReportes());
                        hayReportes = true;
                    }
                }
                if (!hayReportes) {
                    System.out.println("No existen reportes ciudadanos registrados.");
                }
                break;

            case 2:
                System.out.print("Ingrese el ID del reporte a cerrar: ");
                int idReporte = leerEntero();
                for (LugarDeAcopio l : gestor.getLugaresDeAcopio()) {
                    if (l == null) {
                        continue;
                    }
                    for (ReporteDePuntoCritico r : l.getReportes()) {
                        if (r != null && r.getIdDeReporte() == idReporte) {
                            if ("Resuelto".equalsIgnoreCase(r.getEstado())) {
                                System.out.println("Aviso: El reporte ya fue atendido previamente.");
                                return;
                            }
                            System.out.print("Nota de resolución (opcional): ");
                            String nota = scanner.nextLine().trim();
                            if (nota.isEmpty()) {
                                nota = "Atendido y limpiado";
                            }
                            if (gestor.resolverReporte(l, r, nota)) {
                                System.out.println("Reporte #" + idReporte + " cerrado y marcado como 'Resuelto'.");
                            }
                            return;
                        }
                    }
                }
                System.out.println("No se encontró ningún reporte con ID " + idReporte + ".");
                break;

            case 3:
                boolean hayResueltos = false;
                for (LugarDeAcopio l : gestor.getLugaresDeAcopio()) {
                    if (l == null) {
                        continue;
                    }
                    for (ReporteDePuntoCritico r : l.getReportes()) {
                        if (r != null && "Resuelto".equalsIgnoreCase(r.getEstado())) {
                            System.out.println("\nLugar: " + l.getNombreDelCentroDeAcopio());
                            System.out.println(r);
                            hayResueltos = true;
                        }
                    }
                }
                if (!hayResueltos) {
                    System.out.println("No existen reportes resueltos registrados.");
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