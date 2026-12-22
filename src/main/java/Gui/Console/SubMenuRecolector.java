package Gui.Console;

import Dominio.EstadoAcopio;
import Dominio.GestorReciclaje;
import Dominio.GuiaDeReciclaje;
import Dominio.LugarDeAcopio;
import Dominio.Recolector;
import Dominio.Sector;
import Dominio.Zona;
import Util.Validador;

import java.util.Scanner;

public class SubMenuRecolector {

    private Scanner scanner;
    private Validador validador;
    private RegistroDatos registroDatos;
    private GestorReciclaje gestor;

    public SubMenuRecolector(Scanner scanner, Validador validador,
                             RegistroDatos registroDatos, GestorReciclaje gestor) {
        this.scanner = scanner;
        this.validador = validador;
        this.registroDatos = registroDatos;
        this.gestor = gestor;
    }

    public void menuRecolector(Recolector recolector) {
        int opcion;
        do {
            System.out.println("\nMENÚ RECOLECTOR (" + recolector.getNombresYApellidos() + ")");
            System.out.println("1. Actualizar estado de lugar de acopio / Ver puntos críticos");
            System.out.println("2. Gestionar lugares de acopio");
            System.out.println("3. Gestionar guías de reciclaje");
            System.out.println("4. Consultar entregas registradas");
            System.out.println("5. Gestionar mi perfil");
            System.out.println("6. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    gestionarEstadoAcopio(recolector);
                    break;
                case 2:
                    gestionarLugaresDeAcopio();
                    break;
                case 3:
                    gestionarGuiasDeReciclaje();
                    break;
                case 4:
                    System.out.println("\n" + gestor.consultarEntregas());
                    break;
                case 5:
                    gestionarPerfil(recolector);
                    break;
                case 6:
                    System.out.println("Cerrando sesión de Recolector...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 6);
    }

    private void gestionarEstadoAcopio(Recolector recolector) {
        System.out.println("\n--- ESTADO DE LUGARES DE ACOPIO Y PUNTOS CRÍTICOS ---");
        System.out.println("1. Actualizar estado de un lugar de acopio");
        System.out.println("2. Ver reporte de puntos críticos (Lugares LLENOS)");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        if (op == 1) {
            LugarDeAcopio[] lugares = gestor.getLugares();
            if (lugares.length == 0) {
                System.out.println("No existen lugares de acopio registrados.");
                return;
            }
            System.out.println("\n" + gestor.consultarLugaresDeAcopio());
            System.out.print("Índice del lugar de acopio: ");
            int idx = leerEntero();
            if (idx < 0 || idx >= lugares.length) {
                System.out.println("Índice inválido.");
                return;
            }
            EstadoAcopio nuevoEstado = seleccionarEstadoAcopio();
            if (recolector.actualizarEstadoAcopio(lugares[idx], nuevoEstado)) {
                System.out.println("Estado actualizado correctamente a " + nuevoEstado + ".");
            }
        } else if (op == 2) {
            System.out.println("\n" + gestor.notificar());
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private void gestionarLugaresDeAcopio() {
        System.out.println("\n--- GESTIÓN DE LUGARES DE ACOPIO ---");
        System.out.println("1. Crear lugar de acopio");
        System.out.println("2. Consultar lugares de acopio");
        System.out.println("3. Editar lugar de acopio");
        System.out.println("4. Activar / Desactivar lugar de acopio");
        System.out.println("5. Eliminar lugar de acopio");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                String nombre;
                do {
                    System.out.print("Nombre del centro de acopio: ");
                    nombre = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nombre, "Nombre"));

                String direccion;
                do {
                    System.out.print("Dirección: ");
                    direccion = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(direccion, "Dirección"));

                Sector sector = seleccionarSector();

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
                        nombre, direccion, sector, horario, materiales, EstadoAcopio.DISPONIBLE
                );
                if (gestor.crearLugarDeAcopio(nuevo)) {
                    System.out.println("Lugar de acopio registrado correctamente (ID: " + nuevo.getIdDelLugar() + ").");
                }
                break;

            case 2:
                System.out.println("\n" + gestor.consultarLugaresDeAcopio());
                break;

            case 3:
                LugarDeAcopio[] lugares = gestor.getLugares();
                if (lugares.length == 0) {
                    System.out.println("No existen lugares de acopio para editar.");
                    return;
                }
                System.out.println("\n" + gestor.consultarLugaresDeAcopio());
                System.out.print("Índice del lugar a editar: ");
                int idxEdit = leerEntero();
                if (idxEdit < 0 || idxEdit >= lugares.length) {
                    System.out.println("Índice inválido.");
                    return;
                }

                String nuevoNombre;
                do {
                    System.out.print("Nuevo nombre: ");
                    nuevoNombre = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevoNombre, "Nombre"));

                String nuevaDir;
                do {
                    System.out.print("Nueva dirección: ");
                    nuevaDir = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevaDir, "Dirección"));

                Sector nuevoSector = seleccionarSector();

                String nuevoHorario;
                do {
                    System.out.print("Nuevo horario de atención: ");
                    nuevoHorario = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevoHorario, "Horario"));

                String nuevosMat;
                do {
                    System.out.print("Nuevos materiales aceptados: ");
                    nuevosMat = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevosMat, "Materiales"));

                LugarDeAcopio editado = new LugarDeAcopio(
                        nuevoNombre, nuevaDir, nuevoSector,
                        nuevoHorario, nuevosMat, lugares[idxEdit].getEstado()
                );
                if (gestor.editarLugarDeAcopio(idxEdit, editado)) {
                    System.out.println("Lugar de acopio actualizado correctamente.");
                }
                break;

            case 4:
                LugarDeAcopio[] lista = gestor.getLugares();
                if (lista.length == 0) {
                    System.out.println("No existen lugares de acopio registrados.");
                    return;
                }
                System.out.println("\n" + gestor.consultarLugaresDeAcopio());
                System.out.print("Índice del lugar: ");
                int idxEstado = leerEntero();
                if (idxEstado < 0 || idxEstado >= lista.length) {
                    System.out.println("Índice inválido.");
                    return;
                }
                System.out.println("1. Activar lugar (DISPONIBLE)");
                System.out.println("2. Desactivar lugar (LLENO)");
                System.out.print("Seleccione: ");
                int accion = leerEntero();
                if (accion == 1) {
                    lista[idxEstado].activar();
                    System.out.println("Lugar activado correctamente.");
                } else if (accion == 2) {
                    lista[idxEstado].desactivar();
                    System.out.println("Lugar marcado como lleno.");
                } else {
                    System.out.println("Opción inválida.");
                }
                break;

            case 5:
                if (gestor.getLugares().length == 0) {
                    System.out.println("No existen lugares de acopio para eliminar.");
                    return;
                }
                System.out.println("\n" + gestor.consultarLugaresDeAcopio());
                System.out.print("Índice del lugar a eliminar: ");
                int idxDel = leerEntero();
                if (gestor.eliminarLugarDeAcopio(idxDel)) {
                    System.out.println("Lugar de acopio eliminado correctamente.");
                } else {
                    System.out.println("Índice inválido.");
                }
                break;

            default:
                System.out.println("Opción inválida.");
        }
    }

    private void gestionarGuiasDeReciclaje() {
        System.out.println("\n--- GESTIÓN DE GUÍAS DE RECICLAJE ---");
        System.out.println("1. Crear guía de reciclaje");
        System.out.println("2. Consultar guías de reciclaje");
        System.out.println("3. Editar guía de reciclaje");
        System.out.println("4. Eliminar guía de reciclaje");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                String cat;
                do {
                    System.out.print("Categoría (Plástico, Vidrio, Papel, Orgánico): ");
                    cat = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(cat, "Categoría"));

                String inst;
                do {
                    System.out.print("Título e instrucciones: ");
                    inst = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(inst, "Instrucciones"));

                GuiaDeReciclaje nueva = new GuiaDeReciclaje(cat, inst);
                if (gestor.crearGuiaDeReciclaje(nueva)) {
                    System.out.println("Guía registrada correctamente (ID: " + nueva.getIdDeGuia() + ").");
                }
                break;

            case 2:
                System.out.println("\n" + gestor.consultarGuiasDeReciclaje());
                break;

            case 3:
                GuiaDeReciclaje[] guias = gestor.getGuias();
                if (guias.length == 0) {
                    System.out.println("No existen guías para editar.");
                    return;
                }
                System.out.println("\n" + gestor.consultarGuiasDeReciclaje());
                System.out.print("Índice de la guía a editar: ");
                int idxEdit = leerEntero();
                if (idxEdit < 0 || idxEdit >= guias.length) {
                    System.out.println("Índice inválido.");
                    return;
                }

                String nuevaCat;
                do {
                    System.out.print("Nueva categoría (Plástico, Vidrio, Papel, Orgánico): ");
                    nuevaCat = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevaCat, "Categoría"));

                String nuevaInst;
                do {
                    System.out.print("Nuevo título e instrucciones: ");
                    nuevaInst = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevaInst, "Instrucciones"));

                GuiaDeReciclaje editada = new GuiaDeReciclaje(nuevaCat, nuevaInst);
                if (gestor.editarGuiaDeReciclaje(idxEdit, editada)) {
                    System.out.println("Guía actualizada correctamente.");
                }
                break;

            case 4:
                if (gestor.getGuias().length == 0) {
                    System.out.println("No existen guías para eliminar.");
                    return;
                }
                System.out.println("\n" + gestor.consultarGuiasDeReciclaje());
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

    private void gestionarPerfil(Recolector recolector) {
        System.out.println("\n--- MI PERFIL (RECOLECTOR) ---");
        System.out.println("1. Consultar perfil");
        System.out.println("2. Actualizar datos de cuenta");
        System.out.println("3. Cambiar zona asignada");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                System.out.println("\n" + recolector);
                break;
            case 2:
                registroDatos.actualizarCuenta(recolector);
                break;
            case 3:
                Zona nuevaZona = seleccionarZona();
                recolector.setZonaAsignada(nuevaZona);
                System.out.println("Zona asignada actualizada correctamente a " + nuevaZona + ".");
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private Sector seleccionarSector() {
        System.out.println("Seleccione el sector:");
        System.out.println("1. LA_CAROLINA");
        System.out.println("2. EL_EJIDO");
        System.out.println("3. UNIVERSIDAD_CENTRAL");
        System.out.println("4. OTRO");
        System.out.print("Opción: ");
        int op = leerEntero();
        switch (op) {
            case 1: return Sector.LA_CAROLINA;
            case 2: return Sector.EL_EJIDO;
            case 3: return Sector.UNIVERSIDAD_CENTRAL;
            default: return Sector.OTRO;
        }
    }

    private EstadoAcopio seleccionarEstadoAcopio() {
        System.out.println("Seleccione el nuevo estado:");
        System.out.println("1. VACIO");
        System.out.println("2. DISPONIBLE");
        System.out.println("3. LLENO");
        System.out.print("Opción: ");
        int op = leerEntero();
        switch (op) {
            case 1: return EstadoAcopio.VACIO;
            case 2: return EstadoAcopio.DISPONIBLE;
            default: return EstadoAcopio.LLENO;
        }
    }

    private Zona seleccionarZona() {
        System.out.println("Seleccione la zona:");
        System.out.println("1. NORTE");
        System.out.println("2. CENTRO");
        System.out.println("3. SUR");
        System.out.println("4. VALLES");
        System.out.print("Opción: ");
        int op = leerEntero();
        switch (op) {
            case 1: return Zona.NORTE;
            case 2: return Zona.CENTRO;
            case 3: return Zona.SUR;
            default: return Zona.VALLES;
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