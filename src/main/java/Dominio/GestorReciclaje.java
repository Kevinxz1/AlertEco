package Dominio;

import java.util.Arrays;

public class GestorReciclaje {

    private Usuario[] usuarios;
    private LugarDeAcopio[] lugaresDeAcopio;
    private GuiaDeReciclaje[] guiasDeReciclaje;
    private EntregaDeReciclaje[] entregas;

    public GestorReciclaje() {
        this(new Usuario[0], new LugarDeAcopio[0], new GuiaDeReciclaje[0], new EntregaDeReciclaje[0]);
    }

    public GestorReciclaje(Usuario[] usuarios, LugarDeAcopio[] lugaresDeAcopio,
                           GuiaDeReciclaje[] guiasDeReciclaje, EntregaDeReciclaje[] entregas) {
        this.usuarios = new Usuario[0];
        this.lugaresDeAcopio = new LugarDeAcopio[0];
        this.guiasDeReciclaje = new GuiaDeReciclaje[0];
        this.entregas = new EntregaDeReciclaje[0];

        setUsuarios(usuarios);
        setLugaresDeAcopio(lugaresDeAcopio);
        setGuiasDeReciclaje(guiasDeReciclaje);
        setEntregas(entregas);
    }

    public Usuario[] getUsuarios() {
        return usuarios;
    }

    public LugarDeAcopio[] getLugaresDeAcopio() {
        return lugaresDeAcopio;
    }

    public GuiaDeReciclaje[] getGuiasDeReciclaje() {
        return guiasDeReciclaje;
    }

    public EntregaDeReciclaje[] getEntregas() {
        return entregas;
    }

    public void setUsuarios(Usuario[] usuarios) {
        if (usuarios != null) {
            this.usuarios = usuarios;
        } else {
            System.out.println("Error: La lista de usuarios no puede ser nula.");
        }
    }

    public void setLugaresDeAcopio(LugarDeAcopio[] lugaresDeAcopio) {
        if (lugaresDeAcopio != null) {
            this.lugaresDeAcopio = lugaresDeAcopio;
        } else {
            System.out.println("Error: La lista de lugares de acopio no puede ser nula.");
        }
    }

    public void setGuiasDeReciclaje(GuiaDeReciclaje[] guiasDeReciclaje) {
        if (guiasDeReciclaje != null) {
            this.guiasDeReciclaje = guiasDeReciclaje;
        } else {
            System.out.println("Error: La lista de guías de reciclaje no puede ser nula.");
        }
    }

    public void setEntregas(EntregaDeReciclaje[] entregas) {
        if (entregas != null) {
            this.entregas = entregas;
        } else {
            System.out.println("Error: La lista de entregas no puede ser nula.");
        }
    }

    // Sesión
    public Usuario iniciarSesion(String correo, String contrasena) {
        Usuario encontrado = buscarUsuario(correo);
        if (encontrado != null && encontrado.validarCredenciales(correo, contrasena)) {
            return encontrado;
        }
        return null;
    }

    //CRUD: Usuarios
    public boolean crearUsuario(Usuario usuario) {
        if (usuario == null || buscarUsuario(usuario.getCorreoElectronico()) != null) {
            return false;
        }
        for (Usuario actual : usuarios) {
            if (actual != null && actual.equals(usuario)) {
                return false;
            }
        }
        Usuario[] nuevoArreglo = Arrays.copyOf(usuarios, usuarios.length + 1);
        nuevoArreglo[usuarios.length] = usuario;
        this.usuarios = nuevoArreglo;
        return true;
    }

    public String consultarUsuarios() {
        if (usuarios.length == 0) {
            return "No existen usuarios registrados.";
        }
        StringBuilder sb = new StringBuilder("Usuarios registrados:");
        for (int i = 0; i < usuarios.length; i++) {
            sb.append("\n[").append(i).append("] ").append(usuarios[i]);
        }
        return sb.toString();
    }

    public Usuario buscarUsuario(String correo) {
        if (correo == null) {
            return null;
        }
        for (Usuario actual : usuarios) {
            if (actual != null && actual.getCorreoElectronico() != null
                    && actual.getCorreoElectronico().equalsIgnoreCase(correo.trim())) {
                return actual;
            }
        }
        return null;
    }

    public boolean editarUsuario(String correo, Usuario nuevoUsuario) {
        if (correo == null || nuevoUsuario == null) {
            return false;
        }
        int indice = -1;
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i] != null && usuarios[i].getCorreoElectronico() != null
                    && usuarios[i].getCorreoElectronico().equalsIgnoreCase(correo.trim())) {
                indice = i;
                break;
            }
        }
        if (indice == -1) {
            return false;
        }
        for (int i = 0; i < usuarios.length; i++) {
            if (i != indice && usuarios[i] != null) {
                boolean mismoId = usuarios[i].equals(nuevoUsuario);
                boolean mismoCorreo = usuarios[i].getCorreoElectronico() != null
                        && nuevoUsuario.getCorreoElectronico() != null
                        && usuarios[i].getCorreoElectronico().equalsIgnoreCase(nuevoUsuario.getCorreoElectronico().trim());
                if (mismoId || mismoCorreo) {
                    return false;
                }
            }
        }
        usuarios[indice] = nuevoUsuario;
        return true;
    }

    public boolean eliminarUsuario(String correo) {
        if (correo == null) {
            return false;
        }
        int indice = -1;
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i] != null && usuarios[i].getCorreoElectronico() != null
                    && usuarios[i].getCorreoElectronico().equalsIgnoreCase(correo.trim())) {
                indice = i;
                break;
            }
        }
        if (indice == -1) {
            return false;
        }
        Usuario[] nuevoArreglo = new Usuario[usuarios.length - 1];
        for (int i = 0, j = 0; i < usuarios.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = usuarios[i];
            }
        }
        this.usuarios = nuevoArreglo;
        return true;
    }

    //CRUD: Lugares de Acopio
    public boolean crearLugarDeAcopio(LugarDeAcopio lugar) {
        if (lugar == null) {
            return false;
        }
        for (LugarDeAcopio actual : lugaresDeAcopio) {
            if (actual != null && actual.equals(lugar)) {
                return false;
            }
        }
        LugarDeAcopio[] nuevoArreglo = Arrays.copyOf(lugaresDeAcopio, lugaresDeAcopio.length + 1);
        nuevoArreglo[lugaresDeAcopio.length] = lugar;
        this.lugaresDeAcopio = nuevoArreglo;
        return true;
    }

    public String consultarLugaresDeAcopio() {
        if (lugaresDeAcopio.length == 0) {
            return "No existen lugares de acopio registrados.";
        }
        StringBuilder sb = new StringBuilder("Lugares de acopio:");
        for (int i = 0; i < lugaresDeAcopio.length; i++) {
            sb.append("\n[").append(i).append("] ").append(lugaresDeAcopio[i]);
        }
        return sb.toString();
    }

    public boolean editarLugarDeAcopio(int indice, LugarDeAcopio nuevoLugar) {
        if (indice < 0 || indice >= lugaresDeAcopio.length || nuevoLugar == null) {
            return false;
        }
        for (int i = 0; i < lugaresDeAcopio.length; i++) {
            if (i != indice && lugaresDeAcopio[i] != null && lugaresDeAcopio[i].equals(nuevoLugar)) {
                return false;
            }
        }
        lugaresDeAcopio[indice] = nuevoLugar;
        return true;
    }

    public boolean eliminarLugarDeAcopio(int indice) {
        if (indice < 0 || indice >= lugaresDeAcopio.length) {
            return false;
        }
        LugarDeAcopio[] nuevoArreglo = new LugarDeAcopio[lugaresDeAcopio.length - 1];
        for (int i = 0, j = 0; i < lugaresDeAcopio.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = lugaresDeAcopio[i];
            }
        }
        this.lugaresDeAcopio = nuevoArreglo;
        return true;
    }

    //CRUD: Guías de Reciclaje
    public boolean crearGuiaDeReciclaje(GuiaDeReciclaje guia) {
        if (guia == null) {
            return false;
        }
        for (GuiaDeReciclaje actual : guiasDeReciclaje) {
            if (actual != null && actual.equals(guia)) {
                return false;
            }
        }
        GuiaDeReciclaje[] nuevoArreglo = Arrays.copyOf(guiasDeReciclaje, guiasDeReciclaje.length + 1);
        nuevoArreglo[guiasDeReciclaje.length] = guia;
        this.guiasDeReciclaje = nuevoArreglo;
        return true;
    }

    public String consultarGuiasDeReciclaje() {
        if (guiasDeReciclaje.length == 0) {
            return "No existen guías de reciclaje registradas.";
        }
        StringBuilder sb = new StringBuilder("Guías de reciclaje:");
        for (int i = 0; i < guiasDeReciclaje.length; i++) {
            sb.append("\n[").append(i).append("] ").append(guiasDeReciclaje[i]);
        }
        return sb.toString();
    }

    public boolean editarGuiaDeReciclaje(int indice, GuiaDeReciclaje nuevaGuia) {
        if (indice < 0 || indice >= guiasDeReciclaje.length || nuevaGuia == null) {
            return false;
        }
        for (int i = 0; i < guiasDeReciclaje.length; i++) {
            if (i != indice && guiasDeReciclaje[i] != null && guiasDeReciclaje[i].equals(nuevaGuia)) {
                return false;
            }
        }
        guiasDeReciclaje[indice] = nuevaGuia;
        return true;
    }

    public boolean eliminarGuiaDeReciclaje(int indice) {
        if (indice < 0 || indice >= guiasDeReciclaje.length) {
            return false;
        }
        GuiaDeReciclaje[] nuevoArreglo = new GuiaDeReciclaje[guiasDeReciclaje.length - 1];
        for (int i = 0, j = 0; i < guiasDeReciclaje.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = guiasDeReciclaje[i];
            }
        }
        this.guiasDeReciclaje = nuevoArreglo;
        return true;
    }

    // Gestión de Entregas de Reciclaje
    public boolean crearEntrega(EntregaDeReciclaje entrega) {
        if (entrega == null) {
            return false;
        }
        for (EntregaDeReciclaje actual : entregas) {
            if (actual != null && actual.equals(entrega)) {
                return false;
            }
        }
        EntregaDeReciclaje[] nuevoArreglo = Arrays.copyOf(entregas, entregas.length + 1);
        nuevoArreglo[entregas.length] = entrega;
        this.entregas = nuevoArreglo;
        return true;
    }

    public boolean crearEntrega(Usuario usuario, EntregaDeReciclaje entrega) {
        if (usuario == null || !crearEntrega(entrega)) {
            return false;
        }
        usuario.agregarEntrega(entrega);
        return true;
    }

    public String consultarEntregas() {
        if (entregas.length == 0) {
            return "No existen entregas registradas.";
        }
        StringBuilder sb = new StringBuilder("Entregas de reciclaje:");
        for (int i = 0; i < entregas.length; i++) {
            sb.append("\n[").append(i).append("] ").append(entregas[i]);
        }
        return sb.toString();
    }

    //Recolecta todos los reportes levantados por los recolectores para UsuarioDelHogar.visualizarReportes()
    public ReporteDePuntoCritico[] obtenerTodosLosReportes() {
        ReporteDePuntoCritico[] todos = new ReporteDePuntoCritico[0];
        for (Usuario u : usuarios) {
            if (u instanceof Recolector) {
                ReporteDePuntoCritico[] reportesRecolector = ((Recolector) u).getReportes();
                if (reportesRecolector != null && reportesRecolector.length > 0) {
                    int inicio = todos.length;
                    todos = Arrays.copyOf(todos, inicio + reportesRecolector.length);
                    System.arraycopy(reportesRecolector, 0, todos, inicio, reportesRecolector.length);
                }
            }
        }
        return todos;
    }

    @Override
    public String toString() {
        return "GestorReciclaje:" +
                "\n- Usuarios (" + usuarios.length + ")" +
                "\n- Lugares de Acopio (" + lugaresDeAcopio.length + ")" +
                "\n- Guías de Reciclaje (" + guiasDeReciclaje.length + ")" +
                "\n- Entregas (" + entregas.length + ")";
    }
}