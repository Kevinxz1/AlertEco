package Util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class Validador {

    private static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public boolean validarUsuario(String usuario) {
        if (usuario != null && Pattern.matches("^[a-zA-Z0-9-_]+$", usuario.trim())) {
            return true;
        }
        System.out.println("Error: El usuario solo puede contener letras, números y guiones (sin espacios).");
        return false;
    }

    public boolean validarNombre(String nombre) {
        String regex = "^[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+(\\s[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+){1,3}$";
        if (nombre != null && Pattern.matches(regex, nombre.trim())) {
            return true;
        }
        System.out.println("Error: Ingrese entre 2 y 4 palabras iniciando con mayúscula (Ej: Kevin Galeas).");
        return false;
    }

    public boolean validarCorreo(String correo) {
        String regex = "^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (correo != null && Pattern.matches(regex, correo.trim())) {
            return true;
        }
        System.out.println("Error: El correo debe tener un formato válido (Ej: usuario@gmail.com).");
        return false;
    }

    public boolean validarContrasenia(String contrasenia) {
        if (contrasenia != null && Pattern.matches("^.{8,16}$", contrasenia)) {
            return true;
        }
        System.out.println("Error: La contraseña debe tener entre 8 y 16 caracteres.");
        return false;
    }

    public boolean validarSoloNumeros(String numero) {
        if (numero != null && Pattern.matches("^[0-9]{7,15}$", numero.trim())) {
            return true;
        }
        System.out.println("Error: Ingrese solo números (entre 7 y 15 dígitos).");
        return false;
    }

    public boolean validarTextoNoVacio(String texto, String nombreCampo) {
        if (texto != null && !texto.trim().isEmpty()) {
            return true;
        }
        System.out.println("Error: El campo '" + nombreCampo + "' no puede estar vacío.");
        return false;
    }

    public boolean validarEnteroPositivo(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            System.out.println("Error: Debe ingresar un número entero mayor a 0.");
            return false;
        }
        try {
            int valor = Integer.parseInt(texto.trim());
            if (valor > 0) {
                return true;
            }
        } catch (NumberFormatException ignored) {
        }
        System.out.println("Error: Debe ingresar un número entero mayor a 0.");
        return false;
    }

    public boolean validarDecimalPositivo(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            System.out.println("Error: Debe ingresar una cantidad numérica mayor a 0.");
            return false;
        }
        try {
            double valor = Double.parseDouble(texto.trim().replace(",", "."));
            if (valor > 0) {
                return true;
            }
        } catch (NumberFormatException ignored) {
        }
        System.out.println("Error: Debe ingresar un número válido mayor a 0 (Ej: 2.5).");
        return false;
    }

    public boolean validarCategoriaGuia(String categoria) {
        if (categoria != null) {
            String c = categoria.trim();
            if (c.equals("Plástico") || c.equals("Vidrio") || c.equals("Papel") || c.equals("Orgánico")) {
                return true;
            }
        }
        System.out.println("Error: Categoría inválida. Use exactamente: Plástico, Vidrio, Papel u Orgánico.");
        return false;
    }

    public LocalDateTime parsearFechaFutura(String textoFecha) {
        if (textoFecha == null || textoFecha.trim().isEmpty()) {
            System.out.println("Error: La fecha no puede estar vacía.");
            return null;
        }
        try {
            LocalDateTime fecha = LocalDateTime.parse(textoFecha.trim(), FORMATO_FECHA_HORA);
            if (fecha.isBefore(LocalDateTime.now())) {
                System.out.println("Error: No se permite programar recordatorios con fechas pasadas.");
                return null;
            }
            return fecha;
        } catch (DateTimeParseException e) {
            System.out.println("Error: Formato inválido. Use dd/MM/yyyy HH:mm (Ej: 30/12/2026 08:30).");
            return null;
        }
    }
}