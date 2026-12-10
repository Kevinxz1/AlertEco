package Dominio;

import java.util.Arrays;

public class GestorReciclaje {

    private Usuario[] usuarios;
    private LugarDeAcopio[] lugaresDeAcopio;
    private GuiaDeReciclaje[] guiasDeReciclaje;
    private EntregaDeReciclaje[] entregas;
    private PagoDeReciclaje[] pagos;

    //sin parametros
    public GestorReciclaje() {
        this(new Usuario[0], new LugarDeAcopio[0], new GuiaDeReciclaje[0],
                new EntregaDeReciclaje[0], new PagoDeReciclaje[0]);
    }

    //constructor parametrizado
    public GestorReciclaje(Usuario[] usuarios, LugarDeAcopio[] lugaresDeAcopio,
                           GuiaDeReciclaje[] guiasDeReciclaje, EntregaDeReciclaje[] entregas,
                           PagoDeReciclaje[] pagos) {
        this.usuarios = new Usuario[0];
        this.lugaresDeAcopio = new LugarDeAcopio[0];
        this.guiasDeReciclaje = new GuiaDeReciclaje[0];
        this.entregas = new EntregaDeReciclaje[0];
        this.pagos = new PagoDeReciclaje[0];

        setUsuarios(usuarios);
        setLugaresDeAcopio(lugaresDeAcopio);
        setGuiasDeReciclaje(guiasDeReciclaje);
        setEntregas(entregas);
        setPagos(pagos);
    }

    //Constructor copia
    public GestorReciclaje(GestorReciclaje otro) {
        this(otro != null ? Arrays.copyOf(otro.usuarios, otro.usuarios.length) : new Usuario[0],
                otro != null ? Arrays.copyOf(otro.lugaresDeAcopio, otro.lugaresDeAcopio.length) : new LugarDeAcopio[0],
                otro != null ? Arrays.copyOf(otro.guiasDeReciclaje, otro.guiasDeReciclaje.length) : new GuiaDeReciclaje[0],
                otro != null ? Arrays.copyOf(otro.entregas, otro.entregas.length) : new EntregaDeReciclaje[0],
                otro != null ? Arrays.copyOf(otro.pagos, otro.pagos.length) : new PagoDeReciclaje[0]);
    }

    //Get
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

    public PagoDeReciclaje[] getPagos() {
        return pagos;
    }

    //Set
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

    public void setPagos(PagoDeReciclaje[] pagos) {
        if (pagos != null) {
            this.pagos = pagos;
        } else {
            System.out.println("Error: La lista de pagos no puede ser nula.");
        }
    }

    //CRUD: Usuarios
    public boolean crearUsuario(Usuario usuario) {
        if (usuario == null || buscarUsuario(usuario) != null) {
            return false;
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

    public Usuario buscarUsuario(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        for (Usuario actual : usuarios) {
            if (actual != null && actual.equals(usuario)) {
                return actual;
            }
        }
        return null;
    }

    public Usuario buscarUsuario(int indice) {
        if (indice < 0 || indice >= usuarios.length) {
            return null;
        }
        return usuarios[indice];
    }

    public Usuario buscarUsuario(String correo) {
        if (correo == null) {
            return null;
        }
        for (Usuario actual : usuarios) {
            if (actual != null && actual.getCorreoElectronico() != null &&
                    actual.getCorreoElectronico().equalsIgnoreCase(correo.trim())) {
                return actual;
            }
        }
        return null;
    }

    public Usuario buscarUsuarioPorNombre(String nombre) {
        if (nombre == null) {
            return null;
        }
        for (Usuario actual : usuarios) {
            if (actual != null && actual.getNombresYApellidos() != null &&
                    actual.getNombresYApellidos().equalsIgnoreCase(nombre.trim())) {
                return actual;
            }
        }
        return null;
    }

    public Usuario iniciarSesion(String correo, String contrasena) {
        Usuario encontrado = buscarUsuario(correo);
        if (encontrado != null && encontrado.validarCredenciales(correo, contrasena)) {
            return encontrado;
        }
        return null;
    }

    public boolean eliminarUsuario(int indice) {
        if (indice < 0 || indice >= usuarios.length) {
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
        if (lugar == null || buscarLugarDeAcopio(lugar) != null) {
            return false;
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

    public LugarDeAcopio buscarLugarDeAcopio(LugarDeAcopio lugar) {
        if (lugar == null) {
            return null;
        }
        for (LugarDeAcopio actual : lugaresDeAcopio) {
            if (actual != null && actual.equals(lugar)) {
                return actual;
            }
        }
        return null;
    }

    public LugarDeAcopio buscarLugarDeAcopio(int indice) {
        if (indice < 0 || indice >= lugaresDeAcopio.length) {
            return null;
        }
        return lugaresDeAcopio[indice];
    }

    public LugarDeAcopio buscarLugarDeAcopio(String nombreDelCentro) {
        if (nombreDelCentro == null) {
            return null;
        }
        for (LugarDeAcopio actual : lugaresDeAcopio) {
            if (actual != null && actual.getNombreDelCentroDeAcopio() != null &&
                    actual.getNombreDelCentroDeAcopio().equalsIgnoreCase(nombreDelCentro.trim())) {
                return actual;
            }
        }
        return null;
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
        if (guia == null || buscarGuiaDeReciclaje(guia) != null) {
            return false;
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

    public GuiaDeReciclaje buscarGuiaDeReciclaje(GuiaDeReciclaje guia) {
        if (guia == null) {
            return null;
        }
        for (GuiaDeReciclaje actual : guiasDeReciclaje) {
            if (actual != null && actual.equals(guia)) {
                return actual;
            }
        }
        return null;
    }

    public GuiaDeReciclaje buscarGuiaDeReciclaje(int indice) {
        if (indice < 0 || indice >= guiasDeReciclaje.length) {
            return null;
        }
        return guiasDeReciclaje[indice];
    }

    public GuiaDeReciclaje buscarGuiaDeReciclaje(String titulo) {
        if (titulo == null) {
            return null;
        }
        for (GuiaDeReciclaje actual : guiasDeReciclaje) {
            if (actual != null && actual.getTituloEInstrucciones() != null &&
                    actual.getTituloEInstrucciones().equalsIgnoreCase(titulo.trim())) {
                return actual;
            }
        }
        return null;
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

    //CRUD: Entregas de Reciclaje
    public boolean crearEntrega(EntregaDeReciclaje entrega) {
        if (entrega == null || buscarEntrega(entrega) != null) {
            return false;
        }
        EntregaDeReciclaje[] nuevoArreglo = Arrays.copyOf(entregas, entregas.length + 1);
        nuevoArreglo[entregas.length] = entrega;
        this.entregas = nuevoArreglo;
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

    public EntregaDeReciclaje buscarEntrega(EntregaDeReciclaje entrega) {
        if (entrega == null) {
            return null;
        }
        for (EntregaDeReciclaje actual : entregas) {
            if (actual != null && actual.equals(entrega)) {
                return actual;
            }
        }
        return null;
    }

    public EntregaDeReciclaje buscarEntrega(int indice) {
        if (indice < 0 || indice >= entregas.length) {
            return null;
        }
        return entregas[indice];
    }

    public EntregaDeReciclaje buscarEntrega(String tipoDeMaterial) {
        if (tipoDeMaterial == null) {
            return null;
        }
        for (EntregaDeReciclaje actual : entregas) {
            if (actual != null && actual.getTipoDeMaterial() != null &&
                    actual.getTipoDeMaterial().equalsIgnoreCase(tipoDeMaterial.trim())) {
                return actual;
            }
        }
        return null;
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
        return true;
    }

    //CRUD: Pagos de Reciclaje
    public boolean crearPago(PagoDeReciclaje pago) {
        if (pago == null || buscarPago(pago) != null) {
            return false;
        }
        PagoDeReciclaje[] nuevoArreglo = Arrays.copyOf(pagos, pagos.length + 1);
        nuevoArreglo[pagos.length] = pago;
        this.pagos = nuevoArreglo;
        return true;
    }

    public String consultarPagos() {
        if (pagos.length == 0) {
            return "No existen pagos registrados.";
        }
        StringBuilder sb = new StringBuilder("Pagos de reciclaje:");
        for (int i = 0; i < pagos.length; i++) {
            sb.append("\n[").append(i).append("] ").append(pagos[i]);
        }
        return sb.toString();
    }

    public PagoDeReciclaje buscarPago(PagoDeReciclaje pago) {
        if (pago == null) {
            return null;
        }
        for (PagoDeReciclaje actual : pagos) {
            if (actual != null && actual.equals(pago)) {
                return actual;
            }
        }
        return null;
    }

    public PagoDeReciclaje buscarPago(int indice) {
        if (indice < 0 || indice >= pagos.length) {
            return null;
        }
        return pagos[indice];
    }

    public boolean editarPago(int indice, PagoDeReciclaje nuevoPago) {
        if (indice < 0 || indice >= pagos.length || nuevoPago == null) {
            return false;
        }
        for (int i = 0; i < pagos.length; i++) {
            if (i != indice && pagos[i] != null && pagos[i].equals(nuevoPago)) {
                return false;
            }
        }
        pagos[indice] = nuevoPago;
        return true;
    }

    public boolean eliminarPago(int indice) {
        if (indice < 0 || indice >= pagos.length) {
            return false;
        }
        PagoDeReciclaje[] nuevoArreglo = new PagoDeReciclaje[pagos.length - 1];
        for (int i = 0, j = 0; i < pagos.length; i++) {
            if (i != indice) {
                nuevoArreglo[j++] = pagos[i];
            }
        }
        this.pagos = nuevoArreglo;
        return true;
    }

    //
    public boolean registrarReporte(LugarDeAcopio lugar, ReporteDePuntoCritico reporte) {
        LugarDeAcopio lugarEncontrado = buscarLugarDeAcopio(lugar);
        if (lugarEncontrado == null || reporte == null) {
            return false;
        }
        return lugarEncontrado.crearReporte(reporte);
    }

    public boolean resolverReporte(LugarDeAcopio lugar, ReporteDePuntoCritico reporte, String notaDeResolucion) {
        LugarDeAcopio lugarEncontrado = buscarLugarDeAcopio(lugar);
        if (lugarEncontrado == null || reporte == null) {
            return false;
        }
        ReporteDePuntoCritico reporteEncontrado = lugarEncontrado.buscarReporte(reporte);
        if (reporteEncontrado == null) {
            return false;
        }
        return reporteEncontrado.cerrarReporte(notaDeResolucion);
    }

    public boolean validarEntrega(EntregaDeReciclaje entrega) {
        EntregaDeReciclaje entregaEncontrada = buscarEntrega(entrega);
        if (entregaEncontrada == null) {
            return false;
        }
        entregaEncontrada.setEstado("Validada");
        return true;
    }

    public boolean procesarPago(EntregaDeReciclaje entrega, PagoDeReciclaje pago) {
        EntregaDeReciclaje entregaEncontrada = buscarEntrega(entrega);
        if (entregaEncontrada == null || pago == null) {
            return false;
        }
        if (pago.generarPago(entregaEncontrada)) {
            entregaEncontrada.setPagoDeReciclaje(pago);
            return crearPago(pago);
        }
        return false;
    }

    @Override
    public String toString() {
        return "GestorReciclaje:" +
                "\n- Usuarios (" + usuarios.length + ")" +
                "\n- Lugares de Acopio (" + lugaresDeAcopio.length + ")" +
                "\n- Guías de Reciclaje (" + guiasDeReciclaje.length + ")" +
                "\n- Entregas (" + entregas.length + ")" +
                "\n- Pagos (" + pagos.length + ")";
    }
}