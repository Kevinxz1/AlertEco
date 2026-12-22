package Dominio;

import java.util.Arrays;
import java.util.Date;

public class GestorReciclaje implements Notificar {

    private static GestorReciclaje instancia;

    private Usuario[] usuarios;
    private int contadorUsuarios;
    private EntregaDeReciclaje[] entregas;
    private int contadorEntregas;
    private LugarDeAcopio[] lugares;
    private int contadorLugares;
    private GuiaDeReciclaje[] guias;
    private int contadorGuias;

    private GestorReciclaje() {
        this.usuarios = new Usuario[0];
        this.lugares = new LugarDeAcopio[0];
        this.guias = new GuiaDeReciclaje[0];
        this.entregas = new EntregaDeReciclaje[0];
        this.contadorUsuarios = 0;
        this.contadorLugares = 0;
        this.contadorGuias = 0;
        this.contadorEntregas = 0;
    }

    public static GestorReciclaje getInstancia() {
        if (instancia == null) {
            instancia = new GestorReciclaje();
        }
        return instancia;
    }

    public Usuario[] getUsuarios() {
        return usuarios;
    }

    public int getContadorUsuarios() {
        return contadorUsuarios;
    }

    public LugarDeAcopio[] getLugares() {
        return lugares;
    }

    public int getContadorLugares() {
        return contadorLugares;
    }

    public GuiaDeReciclaje[] getGuias() {
        return guias;
    }

    public int getContadorGuias() {
        return contadorGuias;
    }

    public EntregaDeReciclaje[] getEntregas() {
        return entregas;
    }

    public int getContadorEntregas() {
        return contadorEntregas;
    }

    public void setUsuarios(Usuario[] usuarios) {
        if (usuarios != null) {
            this.usuarios = usuarios;
            this.contadorUsuarios = usuarios.length;
        } else {
            System.out.println("Error: La lista de usuarios no puede ser nula.");
        }
    }

    public void setLugares(LugarDeAcopio[] lugares) {
        if (lugares != null) {
            this.lugares = lugares;
            this.contadorLugares = lugares.length;
        } else {
            System.out.println("Error: La lista de lugares de acopio no puede ser nula.");
        }
    }

    public void setGuias(GuiaDeReciclaje[] guias) {
        if (guias != null) {
            this.guias = guias;
            this.contadorGuias = guias.length;
        } else {
            System.out.println("Error: La lista de guías de reciclaje no puede ser nula.");
        }
    }

    public void setEntregas(EntregaDeReciclaje[] entregas) {
        if (entregas != null) {
            this.entregas = entregas;
            this.contadorEntregas = entregas.length;
        } else {
            System.out.println("Error: La lista de entregas no puede ser nula.");
        }
    }

    public boolean validarDuplicado(Object o) {
        if (o instanceof Usuario) {
            Usuario nuevo = (Usuario) o;
            for (Usuario actual : usuarios) {
                if (actual != null) {
                    if (actual.equals(nuevo)) {
                        return true;
                    }
                    if (actual.getCorreoElectronico() != null && nuevo.getCorreoElectronico() != null
                            && actual.getCorreoElectronico().equalsIgnoreCase(nuevo.getCorreoElectronico().trim())) {
                        return true;
                    }
                }
            }
        } else if (o instanceof LugarDeAcopio) {
            LugarDeAcopio nuevo = (LugarDeAcopio) o;
            for (LugarDeAcopio actual : lugares) {
                if (actual != null && actual.equals(nuevo)) {
                    return true;
                }
            }
        } else if (o instanceof GuiaDeReciclaje) {
            GuiaDeReciclaje nueva = (GuiaDeReciclaje) o;
            for (GuiaDeReciclaje actual : guias) {
                if (actual != null && actual.equals(nueva)) {
                    return true;
                }
            }
        } else if (o instanceof EntregaDeReciclaje) {
            EntregaDeReciclaje nueva = (EntregaDeReciclaje) o;
            for (EntregaDeReciclaje actual : entregas) {
                if (actual != null && actual.equals(nueva)) {
                    return true;
                }
            }
        }
        return false;
    }

    // Precarga al menos 5 objetos por cada asociación si aún no están cargados
    public void inicializar() {
        if (contadorUsuarios > 0 || contadorLugares > 0 || contadorGuias > 0 || contadorEntregas > 0) {
            return;
        }

        UsuarioDelHogar u1 = new UsuarioDelHogar("Kevin Galeas", "kevin@gmail.com", "0991111111", "La Carolina", "12345678", "Activo");
        UsuarioDelHogar u2 = new UsuarioDelHogar("Ana Torres", "ana@gmail.com", "0992222222", "El Ejido", "12345678", "Activo");
        UsuarioDelHogar u3 = new UsuarioDelHogar("Luis Pérez", "luis@gmail.com", "0993333333", "Universidad Central", "12345678", "Activo");
        Recolector r1 = new Recolector("Carlos Ruiz", "carlos@gmail.com", "0994444444", "Norte", "12345678", "Activo", Zona.NORTE);
        Recolector r2 = new Recolector("María Vega", "maria@gmail.com", "0995555555", "Centro", "12345678", "Activo", Zona.CENTRO);

        u1.inicializar();

        crearUsuario(u1);
        crearUsuario(u2);
        crearUsuario(u3);
        crearUsuario(r1);
        crearUsuario(r2);

        LugarDeAcopio l1 = new LugarDeAcopio("Punto Eco Norte", "Av. Amazonas", Sector.LA_CAROLINA, "08:00 - 17:00", "Plástico, Papel", EstadoAcopio.DISPONIBLE);
        LugarDeAcopio l2 = new LugarDeAcopio("Punto Eco Ejido", "Av. Patria", Sector.EL_EJIDO, "08:00 - 16:00", "Vidrio, Plástico", EstadoAcopio.LLENO);
        LugarDeAcopio l3 = new LugarDeAcopio("Punto Eco UCE", "Av. América", Sector.UNIVERSIDAD_CENTRAL, "07:00 - 18:00", "Papel, Cartón", EstadoAcopio.DISPONIBLE);
        LugarDeAcopio l4 = new LugarDeAcopio("Punto Eco Sur", "Av. Maldonado", Sector.QUICENTRO_SUR, "09:00 - 17:00", "Plástico, Vidrio", EstadoAcopio.VACIO);
        LugarDeAcopio l5 = new LugarDeAcopio("Punto Eco Valle", "Av. Interoceánica", Sector.CUMBAYA, "08:00 - 15:00", "Todos", EstadoAcopio.LLENO);

        crearLugarDeAcopio(l1);
        crearLugarDeAcopio(l2);
        crearLugarDeAcopio(l3);
        crearLugarDeAcopio(l4);
        crearLugarDeAcopio(l5);

        crearGuiaDeReciclaje("Plástico", "Enjuagar y aplastar botellas PET.");
        crearGuiaDeReciclaje("Vidrio", "Separar botellas limpias sin tapa.");
        crearGuiaDeReciclaje("Papel", "Doblar cajas y mantener el papel seco.");
        crearGuiaDeReciclaje("Orgánico", "Separar restos de frutas y verduras.");
        crearGuiaDeReciclaje("Plástico", "Guardar tapas plásticas por separado.");

        crearEntrega(new EntregaDeReciclaje("Plástico", 2.5, new Date(), "Botellas limpias", u1, l1));
        crearEntrega(new EntregaDeReciclaje("Vidrio", 3.0, new Date(), "Frascos de vidrio", u2, l2));
        crearEntrega(new EntregaDeReciclaje("Papel", 4.0, new Date(), "Cuadernos usados", u3, l3));
        crearEntrega(new EntregaDeReciclaje("Plástico", 1.5, new Date(), "Envases varios", u1, l4));
        crearEntrega(new EntregaDeReciclaje("Papel", 2.0, new Date(), "Cartón doblado", u2, l5));
    }

    public Usuario iniciarSesion(String correo, String contrasena) {
        Usuario encontrado = buscarUsuario(correo);
        if (encontrado != null && encontrado.validarCredenciales(correo, contrasena)) {
            return encontrado;
        }
        return null;
    }

    // CRUD: Usuarios (arreglo heterogéneo: UsuarioDelHogar y Recolector)
    public boolean crearUsuario(Usuario usuario) {
        if (usuario == null || validarDuplicado(usuario)) {
            return false;
        }
        Usuario[] nuevoArreglo = Arrays.copyOf(usuarios, usuarios.length + 1);
        nuevoArreglo[usuarios.length] = usuario;
        this.usuarios = nuevoArreglo;
        this.contadorUsuarios = this.usuarios.length;
        return true;
    }

    public boolean crearUsuario(String nombres, String correo, String telefono, String direccion, String contrasena, String estado) {
        UsuarioDelHogar nuevo = new UsuarioDelHogar(nombres, correo, telefono, direccion, contrasena, estado);
        return crearUsuario(nuevo);
    }

    public boolean crearUsuario(String nombres, String correo, String telefono, String direccion, String contrasena, String estado, Zona zona) {
        Recolector nuevo = new Recolector(nombres, correo, telefono, direccion, contrasena, estado, zona);
        return crearUsuario(nuevo);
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
        this.contadorUsuarios = this.usuarios.length;
        return true;
    }

    public boolean eliminarUsuario(Usuario usuario) {
        if (usuario == null || usuario.getCorreoElectronico() == null) {
            return false;
        }
        return eliminarUsuario(usuario.getCorreoElectronico());
    }

    // CRUD: Lugares de Acopio
    public boolean crearLugarDeAcopio(LugarDeAcopio lugar) {
        if (lugar == null || validarDuplicado(lugar)) {
            return false;
        }
        LugarDeAcopio[] nuevoArreglo = Arrays.copyOf(lugares, lugares.length + 1);
        nuevoArreglo[lugares.length] = lugar;
        this.lugares = nuevoArreglo;
        this.contadorLugares = this.lugares.length;
        return true;
    }

    public boolean crearLugarDeAcopio(String nombre, String direccion, Sector sector, String horario, String materiales, EstadoAcopio estado) {
        LugarDeAcopio nuevo = new LugarDeAcopio(nombre, direccion, sector, horario, materiales, estado);
        return crearLugarDeAcopio(nuevo);
    }

    public String consultarLugaresDeAcopio() {
        if (lugares.length == 0) {
            return "No existen lugares de acopio registrados.";
        }
        StringBuilder sb = new StringBuilder("Lugares de acopio:");
        for (int i = 0; i < lugares.length; i++) {
            sb.append("\n[").append(i).append("] ").append(lugares[i]);
        }
        return sb.toString();
    }

    public boolean editarLugarDeAcopio(int indice, LugarDeAcopio nuevoLugar) {
        if (indice < 0 || indice >= lugares.length || nuevoLugar == null) {
            return false;
        }
        for (int i = 0; i < lugares.length; i++) {
            if (i != indice && lugares[i] != null && lugares[i].equals(nuevoLugar)) {
                return false;
            }
        }
        lugares[indice] = nuevoLugar;
        return true;
    }

    public boolean eliminarLugarDeAcopio(int indice) {
        if (indice < 0 || indice >= lugares.length) {
            return false;
        }
        LugarDeAcopio[] nuevoArreglo = new LugarDeAcopio[lugares.length - 1];
        for (int i = 0, j = 0; i < lugares.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = lugares[i];
            }
        }
        this.lugares = nuevoArreglo;
        this.contadorLugares = this.lugares.length;
        return true;
    }

    public boolean eliminarLugarDeAcopio(LugarDeAcopio lugar) {
        if (lugar == null) {
            return false;
        }
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null && lugares[i].equals(lugar)) {
                return eliminarLugarDeAcopio(i);
            }
        }
        return false;
    }

    // CRUD: Guías de Reciclaje
    public boolean crearGuiaDeReciclaje(GuiaDeReciclaje guia) {
        if (guia == null || validarDuplicado(guia)) {
            return false;
        }
        GuiaDeReciclaje[] nuevoArreglo = Arrays.copyOf(guias, guias.length + 1);
        nuevoArreglo[guias.length] = guia;
        this.guias = nuevoArreglo;
        this.contadorGuias = this.guias.length;
        return true;
    }

    public boolean crearGuiaDeReciclaje(String categoria, String tituloEInstrucciones) {
        GuiaDeReciclaje nueva = new GuiaDeReciclaje(categoria, tituloEInstrucciones);
        return crearGuiaDeReciclaje(nueva);
    }

    public String consultarGuiasDeReciclaje() {
        if (guias.length == 0) {
            return "No existen guías de reciclaje registradas.";
        }
        StringBuilder sb = new StringBuilder("Guías de reciclaje:");
        for (int i = 0; i < guias.length; i++) {
            sb.append("\n[").append(i).append("] ").append(guias[i]);
        }
        return sb.toString();
    }

    public boolean editarGuiaDeReciclaje(int indice, GuiaDeReciclaje nuevaGuia) {
        if (indice < 0 || indice >= guias.length || nuevaGuia == null) {
            return false;
        }
        for (int i = 0; i < guias.length; i++) {
            if (i != indice && guias[i] != null && guias[i].equals(nuevaGuia)) {
                return false;
            }
        }
        guias[indice] = nuevaGuia;
        return true;
    }

    public boolean eliminarGuiaDeReciclaje(int indice) {
        if (indice < 0 || indice >= guias.length) {
            return false;
        }
        GuiaDeReciclaje[] nuevoArreglo = new GuiaDeReciclaje[guias.length - 1];
        for (int i = 0, j = 0; i < guias.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = guias[i];
            }
        }
        this.guias = nuevoArreglo;
        this.contadorGuias = this.guias.length;
        return true;
    }

    public boolean eliminarGuiaDeReciclaje(GuiaDeReciclaje guia) {
        if (guia == null) {
            return false;
        }
        for (int i = 0; i < guias.length; i++) {
            if (guias[i] != null && guias[i].equals(guia)) {
                return eliminarGuiaDeReciclaje(i);
            }
        }
        return false;
    }

    // CRUD: Entregas de Reciclaje
    public boolean crearEntrega(EntregaDeReciclaje entrega) {
        if (entrega == null || validarDuplicado(entrega)) {
            return false;
        }
        EntregaDeReciclaje[] nuevoArreglo = Arrays.copyOf(entregas, entregas.length + 1);
        nuevoArreglo[entregas.length] = entrega;
        this.entregas = nuevoArreglo;
        this.contadorEntregas = this.entregas.length;
        return true;
    }

    public boolean crearEntrega(String tipoDeMaterial, double pesoEnKg, Date fecha, String observaciones,
                                UsuarioDelHogar cliente, LugarDeAcopio lugar) {
        EntregaDeReciclaje nueva = new EntregaDeReciclaje(tipoDeMaterial, pesoEnKg, fecha, observaciones, cliente, lugar);
        return crearEntrega(nueva);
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

    public boolean editarEntrega(int indice, EntregaDeReciclaje nuevaEntrega) {
        if (indice < 0 || indice >= entregas.length || nuevaEntrega == null) {
            return false;
        }
        for (int i = 0; i < entregas.length; i++) {
            if (i != indice && entregas[i] != null && entregas[i].equals(nuevaEntrega)) {
                return false;
            }
        }
        entregas[indice] = nuevaEntrega;
        return true;
    }

    public boolean eliminarEntrega(int indice) {
        if (indice < 0 || indice >= entregas.length) {
            return false;
        }
        EntregaDeReciclaje[] nuevoArreglo = new EntregaDeReciclaje[entregas.length - 1];
        for (int i = 0, j = 0; i < entregas.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = entregas[i];
            }
        }
        this.entregas = nuevoArreglo;
        this.contadorEntregas = this.entregas.length;
        return true;
    }

    public boolean eliminarEntrega(EntregaDeReciclaje entrega) {
        if (entrega == null) {
            return false;
        }
        for (int i = 0; i < entregas.length; i++) {
            if (entregas[i] != null && entregas[i].equals(entrega)) {
                return eliminarEntrega(i);
            }
        }
        return false;
    }

    public String reportePuntoCritico() {
        StringBuilder sb = new StringBuilder("Reporte de Puntos Críticos (Lugares LLENOS):");
        int criticos = 0;
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null && lugares[i].getEstado() == EstadoAcopio.LLENO) {
                sb.append("\n[").append(criticos).append("] ").append(lugares[i]);
                criticos++;
            }
        }
        if (criticos == 0) {
            return "No existen puntos críticos actualmente.";
        }
        return sb.toString();
    }

    @Override
    public String notificar() {
        return "Notificación del sistema AlertEco:\n" + reportePuntoCritico();
    }

    @Override
    public String toString() {
        return "GestorReciclaje:" +
                "\n- Usuarios (" + contadorUsuarios + ")" +
                "\n- Lugares de Acopio (" + contadorLugares + ")" +
                "\n- Guías de Reciclaje (" + contadorGuias + ")" +
                "\n- Entregas (" + contadorEntregas + ")";
    }
}