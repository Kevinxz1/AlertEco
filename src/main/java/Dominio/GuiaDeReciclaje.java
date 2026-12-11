package Dominio;

import java.util.Objects;

public class GuiaDeReciclaje {

    private int idDeGuia;
    private String categoria;
    private String tituloEInstrucciones;

    public GuiaDeReciclaje() {
        this(1, "Plástico", "Reciclaje de botellas PET: Enjuagar, aplastar y retirar la tapa.");
    }

    public GuiaDeReciclaje(int idDeGuia, String categoria, String tituloEInstrucciones) {
        this.idDeGuia = 1;
        this.categoria = "Plástico";
        this.tituloEInstrucciones = "Reciclaje de botellas PET: Enjuagar, aplastar y retirar la tapa.";

        setIdDeGuia(idDeGuia);
        setCategoria(categoria);
        setTituloEInstrucciones(tituloEInstrucciones);
    }

    public int getIdDeGuia() {
        return idDeGuia;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getTituloEInstrucciones() {
        return tituloEInstrucciones;
    }

    public void setIdDeGuia(int idDeGuia) {
        if (idDeGuia > 0) {
            this.idDeGuia = idDeGuia;
        } else {
            System.out.println("Error: El ID de la guía debe ser mayor a 0.");
        }
    }

    public void setCategoria(String categoria) {
        if (categoria != null && (categoria.equalsIgnoreCase("Plástico")
                || categoria.equalsIgnoreCase("Vidrio")
                || categoria.equalsIgnoreCase("Papel")
                || categoria.equalsIgnoreCase("Orgánico"))) {
            this.categoria = categoria;
        } else {
            System.out.println("Error: Categoría no válida. Se asignó 'Sin clasificar'.");
            this.categoria = "Sin clasificar";
        }
    }

    public void setTituloEInstrucciones(String tituloEInstrucciones) {
        if (tituloEInstrucciones != null && !tituloEInstrucciones.trim().isEmpty()) {
            this.tituloEInstrucciones = tituloEInstrucciones;
        } else {
            System.out.println("Error: El título e instrucciones no pueden estar vacíos.");
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuiaDeReciclaje)) {
            return false;
        }
        GuiaDeReciclaje otra = (GuiaDeReciclaje) obj;
        return this.idDeGuia == otra.idDeGuia;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDeGuia);
    }

    @Override
    public String toString() {
        return "Datos de la Guía de Reciclaje:" +
                "\n- ID Guía: " + idDeGuia +
                "\n- Categoría: " + categoria +
                "\n- Título e Instrucciones: " + tituloEInstrucciones;
    }
}