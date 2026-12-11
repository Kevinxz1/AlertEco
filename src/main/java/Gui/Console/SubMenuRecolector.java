package Gui.Console;

import Dominio.GestorReciclaje;
import Dominio.GuiaDeReciclaje;
import Dominio.LugarDeAcopio;
import Dominio.Recolector;
import Dominio.ReporteDePuntoCritico;
import Util.Validador;

import java.util.Scanner;

public class SubMenuRecolector {

    private Scanner scanner;
    private Validador validador;
    private RegistroDatos registroDatos;
    private GestorReciclaje gestor;

    private int siguienteIdReporte = 2;
    private int siguienteIdLugar = 3;
    private int siguienteIdGuia = 3;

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
            System.out.println("1. Gestionar reportes de puntos críticos");
            System.out.println("2. Gestionar lugares de acopio");
            System.out.println("3. Gestionar guías de reciclaje");
            System.out.println("4. Consultar entregas registradas");
            System.out.println("5. Gestionar mi perfil");
            System.out.println("6. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    gestionarReportes(recolector);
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

    private void gestionarReportes(Recolector recolector) {
        System.out.println("\n--- REPORTES DE PUNTOS CRÍTICOS ---");
        System.out.println("1. Levantar nuevo reporte");
        System.out.println("2. Consultar mis reportes");
        System.out.println("3. Actualizar reporte");
        System.out.println("4. Eliminar reporte");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                levantarReporte(recolector);
                break;
            case 2:
                System.out.println("\n" + recolector.consultarReporte());
                break;
            case 3:
                actualizarReporte(recolector);
                break;
            case 4:
                eliminarReporte(recolector);
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private void levantarReporte(Recolector recolector) {
        LugarDeAcopio[] lugares = gestor.getLugaresDeAcopio();
        if (lugares.length == 0) {
            System.out.println("No existen lugares de acopio registrados para asociar el reporte.");
            return;
        }

        System.out.println("\nSeleccione el lugar de acopio afectado:");
        for (int i = 0; i < lugares.length; i++) {
            System.out.println("[" + i + "] " + lugares[i].getNombreDelCentroDeAcopio()
                    + " - " + lugares[i].getDireccionSector() + " (" + lugares[i].getEstado() + ")");
        }
        System.out.print("Índice del lugar de acopio: ");
        int idxLugar = leerEntero();
        if (idxLugar < 0 || idxLugar >= lugares.length) {
            System.out.println("Error: Índice de lugar de acopio inválido.");
            return;
        }

        String sector;
        do {
            System.out.print("Sector / referencia de ubicación: ");
            sector = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(sector, "Sector"));

        String descripcion;
        do {
            System.out.print("Descripción del problema: ");
            descripcion = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(descripcion, "Descripción"));

        System.out.print("Fotografía de evidencia (opcional): ");
        String foto = scanner.nextLine().trim();
        if (foto.isEmpty()) {
            foto = "Sin evidencia";
        }

        ReporteDePuntoCritico nuevo = new ReporteDePuntoCritico(
                siguienteIdReporte++, sector, descripcion, foto, "Abierto", lugares[idxLugar]
        );

        if (recolector.levantarReporte(nuevo)) {
            System.out.println("Reporte levantado correctamente (ID: " + nuevo.getIdDeReporte() + ").");
        } else {
            System.out.println("No se pudo registrar el reporte.");
        }
    }

    private void actualizarReporte(Recolector recolector) {
        ReporteDePuntoCritico[] reportes = recolector.getReportes();
        if (reportes.length == 0) {
            System.out.println("No existen reportes registrados para actualizar.");
            return;
        }
        System.out.println("\n" + recolector.consultarReporte());
        System.out.print("Índice del reporte a actualizar: ");
        int idx = leerEntero();
        if (idx < 0 || idx >= reportes.length) {
            System.out.println("Índice inválido.");
            return;
        }

        ReporteDePuntoCritico actual = reportes[idx];
        String nuevaDesc;
        do {
            System.out.print("Nueva descripción del problema: ");
            nuevaDesc = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(nuevaDesc, "Descripción"));

        String nuevoEstado;
        do {
            System.out.print("Nuevo estado (Abierto / En proceso / Resuelto): ");
            nuevoEstado = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(nuevoEstado, "Estado"));

        ReporteDePuntoCritico actualizado = new ReporteDePuntoCritico(
                actual.getIdDeReporte(),
                actual.getSectorReferenciaDeUbicacion(),
                nuevaDesc,
                actual.getFotografiaDeEvidencia(),
                nuevoEstado,
                actual.getLugarDeAcopio()
        );

        if (recolector.actualizarReporte(idx, actualizado)) {
            System.out.println("Reporte actualizado correctamente.");
        } else {
            System.out.println("No se pudo actualizar el reporte.");
        }
    }

    private void eliminarReporte(Recolector recolector) {
        if (recolector.getReportes().length == 0) {
            System.out.println("No existen reportes para eliminar.");
            return;
        }
        System.out.println("\n" + recolector.consultarReporte());
        System.out.print("Índice del reporte a eliminar: ");
        int idx = leerEntero();
        if (recolector.eliminarReporte(idx)) {
            System.out.println("Reporte eliminado correctamente.");
        } else {
            System.out.println("Índice inválido.");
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
                    System.out.print("Dirección / sector: ");
                    direccion = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(direccion, "Dirección"));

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
                break;

            case 3:
                LugarDeAcopio[] lugares = gestor.getLugaresDeAcopio();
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
                    System.out.print("Nueva dirección / sector: ");
                    nuevaDir = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevaDir, "Dirección"));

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
                        lugares[idxEdit].getIdDelLugar(), nuevoNombre, nuevaDir,
                        nuevoHorario, nuevosMat, lugares[idxEdit].getEstado()
                );
                if (gestor.editarLugarDeAcopio(idxEdit, editado)) {
                    System.out.println("Lugar de acopio actualizado correctamente.");
                }
                break;

            case 4:
                LugarDeAcopio[] lista = gestor.getLugaresDeAcopio();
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
                System.out.println("1. Activar lugar");
                System.out.println("2. Desactivar lugar");
                System.out.print("Seleccione: ");
                int accion = leerEntero();
                if (accion == 1) {
                    lista[idxEstado].activar();
                    System.out.println("Lugar activado correctamente.");
                } else if (accion == 2) {
                    lista[idxEstado].desactivar();
                    System.out.println("Lugar desactivado correctamente.");
                } else {
                    System.out.println("Opción inválida.");
                }
                break;

            case 5:
                if (gestor.getLugaresDeAcopio().length == 0) {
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

                GuiaDeReciclaje nueva = new GuiaDeReciclaje(siguienteIdGuia++, cat, inst);
                if (gestor.crearGuiaDeReciclaje(nueva)) {
                    System.out.println("Guía registrada correctamente.");
                }
                break;

            case 2:
                System.out.println("\n" + gestor.consultarGuiasDeReciclaje());
                break;

            case 3:
                GuiaDeReciclaje[] guias = gestor.getGuiasDeReciclaje();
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

                GuiaDeReciclaje editada = new GuiaDeReciclaje(
                        guias[idxEdit].getIdDeGuia(), nuevaCat, nuevaInst
                );
                if (gestor.editarGuiaDeReciclaje(idxEdit, editada)) {
                    System.out.println("Guía actualizada correctamente.");
                }
                break;

            case 4:
                if (gestor.getGuiasDeReciclaje().length == 0) {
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
                String nuevaZona;
                do {
                    System.out.print("Nueva zona asignada: ");
                    nuevaZona = scanner.nextLine().trim();
                } while (!validador.validarTextoNoVacio(nuevaZona, "Zona asignada"));
                recolector.setZonaAsignada(nuevaZona);
                System.out.println("Zona asignada actualizada correctamente.");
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