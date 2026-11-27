package Gui.Console;

import Dominio.Administrador;
import Dominio.EntregaDeReciclaje;
import Dominio.GuiaDeReciclaje;
import Dominio.LugarDeAcopio;
import Dominio.PagoDeReciclaje;
import Dominio.Recordatorio;
import Dominio.ReporteDePuntoCritico;
import Dominio.UsuarioDelHogar;
import Util.Validador;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Scanner;

public class SubMenuUsuarioHogar {

    private Scanner scanner;
    private Validador validador;
    private RegistroDatos registroDatos;
    private Administrador admin;
    private int siguienteIdEntrega = 2;
    private int siguienteIdReporte = 2;
    private int siguienteIdRecordatorio = 2;

    public SubMenuUsuarioHogar(Scanner scanner, Validador validador,
                               RegistroDatos registroDatos, Administrador admin) {
        this.scanner = scanner;
        this.validador = validador;
        this.registroDatos = registroDatos;
        this.admin = admin;
    }

    public void menuUsuarioHogar(UsuarioDelHogar usuario) {
        int opcion;
        do {
            System.out.println("MENÚ USUARIO DEL HOGAR (" + usuario.getNombresYApellidos() + ")");
            System.out.println("1. Gestionar mi cuenta ");
            System.out.println("2. Registrar entrega de reciclaje ");
            System.out.println("3. Consultar historial de entregas ");
            System.out.println("4. Consultar lugares de acopio y horarios");
            System.out.println("5. Consultar y buscar guías de reciclaje ");
            System.out.println("6. Gestionar reportes de puntos críticos ");
            System.out.println("7. Configurar recordatorios ");
            System.out.println("8. Consultar historial de pagos ");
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
                    System.out.println("\n" + usuario.consultarEntregasRegistradas());
                    break;
                case 4:
                    consultarLugaresDeAcopio();
                    break;
                case 5:
                    consultarGuias();
                    break;
                case 6:
                    gestionarPuntosCriticos(usuario);
                    break;
                case 7:
                    gestionarRecordatorios(usuario);
                    break;
                case 8:
                    System.out.println("\n" + usuario.consultarPagosRecibidos());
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
        System.out.println("3. Desactivar / eliminar cuenta");
        System.out.println("4. Volver");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        switch (op) {
            case 1:
                System.out.println("\n" + usuario.consultarCuenta());
                break;
            case 2:
                registroDatos.actualizarCuenta(usuario);
                break;
            case 3:
                System.out.print("¿Confirma que desea desactivar su cuenta? (S/N): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("S")) {
                    usuario.eliminarCuenta();
                    System.out.println("Cuenta desactivada correctamente. Saliendo de la sesión...");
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
        LugarDeAcopio[] lugares = admin.getLugaresDeAcopioGestionados();
        if (lugares.length == 0) {
            System.out.println("No existen lugares de acopio disponibles. Contacte al administrador.");
            return;
        }

        System.out.println("REGISTRAR ENTREGA DE RECICLAJE");
        String material;
        do {
            System.out.print("Tipo de material (Plástico, Papel, Vidrio, Cartón): ");
            material = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(material, "Tipo de material"));

        String pesoTexto;
        do {
            System.out.print("Peso o cantidad aproximada (kg): ");
            pesoTexto = scanner.nextLine().trim();
        } while (!validador.validarDecimalPositivo(pesoTexto));
        double peso = Double.parseDouble(pesoTexto.replace(",", "."));

        System.out.println("\nSeleccione el lugar de acopio destino:");
        for (int i = 0; i < lugares.length; i++) {
            System.out.println("[" + i + "] " + lugares[i].getNombreDelCentroDeAcopio()
                    + " - " + lugares[i].getDireccionSector() + " (" + lugares[i].getEstado() + ")");
        }
        System.out.print("Índice del lugar de acopio: ");
        int idxLugar = leerEntero();
        LugarDeAcopio destino = admin.buscarLugarDeAcopio(idxLugar);
        if (destino == null) {
            System.out.println("Error: Índice de lugar de acopio inválido.");
            return;
        }

        String obs;
        do {
            System.out.print("Observaciones: ");
            obs = scanner.nextLine().trim();
        } while (!validador.validarTextoNoVacio(obs, "Observaciones"));

        EntregaDeReciclaje nueva = new EntregaDeReciclaje(
                siguienteIdEntrega++, material, peso, new Date(), "Pendiente", obs,
                destino, new PagoDeReciclaje()
        );

        if (usuario.crearEntregaRegistrada(nueva)) {
            System.out.println("Entrega registrada correctamente con estado 'Pendiente' (ID: " + nueva.getIdEntrega() + ").");
        } else {
            System.out.println("No se pudo registrar la entrega.");
        }
    }

    private void consultarLugaresDeAcopio() {
        LugarDeAcopio[] lugares = admin.getLugaresDeAcopioGestionados();
        if (lugares.length == 0) {
            System.out.println("No existen lugares de acopio registrados.");
            return;
        }
        System.out.print(" Filtrar por sector o material (deje vacío para ver todos): ");
        String filtro = scanner.nextLine().trim().toLowerCase();

        boolean encontro = false;
        for (int i = 0; i < lugares.length; i++) {
            LugarDeAcopio l = lugares[i];
            if (filtro.isEmpty()
                    || l.getDireccionSector().toLowerCase().contains(filtro)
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
        GuiaDeReciclaje[] guias = admin.getGuiasPublicadas();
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
            System.out.println("\n" + admin.consultarGuiasPublicadas());
        } else if (op == 2) {
            System.out.print("Ingrese categoría a buscar: ");
            String cat = scanner.nextLine().trim();
            boolean encontro = false;
            for (GuiaDeReciclaje g : guias) {
                if (g != null && g.perteneceACategoria(cat)) {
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

    private void gestionarPuntosCriticos(UsuarioDelHogar usuario) {
        System.out.println("\nREPORTS DE PUNTOS CRÍTICOS");
        System.out.println("1. Crear nuevo reporte (H6.1)");
        System.out.println("2. Consultar mis reportes (H6.2)");
        System.out.print("Seleccione: ");
        int op = leerEntero();

        if (op == 1) {
            String sector;
            do {
                System.out.print("Sector / referencia de ubicación: ");
                sector = scanner.nextLine().trim();
            } while (!validador.validarTextoNoVacio(sector, "Sector"));

            String desc;
            do {
                System.out.print("Descripción del problema: ");
                desc = scanner.nextLine().trim();
            } while (!validador.validarTextoNoVacio(desc, "Descripción"));

            System.out.print("Nombre de fotografía de evidencia (opcional): ");
            String foto = scanner.nextLine().trim();
            if (foto.isEmpty()) {
                foto = "Sin evidencia";
            }

            ReporteDePuntoCritico reporte = new ReporteDePuntoCritico(
                    siguienteIdReporte++, sector, desc, foto, "Abierto", "Sin resolución", new Date()
            );

            if (usuario.crearReporteCreado(reporte)) {
                System.out.println("Reporte publicado correctamente con estado 'Abierto' (ID: " + reporte.getIdDeReporte() + ").");
            } else {
                System.out.println("No se pudo crear el reporte.");
            }
        } else if (op == 2) {
            System.out.println("\n" + usuario.consultarReportesCreados());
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

                Recordatorio rec = new Recordatorio(siguienteIdRecordatorio++, titulo, fecha, frecuencia);
                if (usuario.crearRecordatorio(rec)) {
                    System.out.println("Recordatorio programado correctamente.");
                }
                break;

            case 2:
                System.out.println("\n" + usuario.consultarRecordatorios());
                break;

            case 3:
                System.out.println("\n" + usuario.consultarRecordatorios());
                if (usuario.getRecordatorios().length == 0) {
                    return;
                }
                System.out.print("Índice del recordatorio a modificar: ");
                int idxEdit = leerEntero();
                Recordatorio actual = usuario.buscarRecordatorio(idxEdit);
                if (actual == null) {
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

                Recordatorio editado = new Recordatorio(actual.getIdDeRecordatorio(), nuevoTitulo, nuevaFecha, nuevaFrec);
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