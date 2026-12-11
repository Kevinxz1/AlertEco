package test;

import Dominio.GuiaDeReciclaje;

public class TestGuiaDeReciclaje {

    public void probarGuiaDeReciclaje() {
        System.out.println("TEST GUÍA DE RECICLAJE");

        GuiaDeReciclaje guiaDefecto = new GuiaDeReciclaje();
        GuiaDeReciclaje guiaVidrio = new GuiaDeReciclaje(2, "Vidrio", "Separar botellas sin tapa.");
        GuiaDeReciclaje guiaMismoId = new GuiaDeReciclaje(2, "Papel", "Otra guía con ID repetido.");

        System.out.println("Guía por defecto:\n" + guiaDefecto);
        System.out.println("\nGuía parametrizada:\n" + guiaVidrio);

        // Validación de regla de negocio en categoría
        System.out.println("\nVALIDACIÓN DE CATEGORÍA INVÁLIDA");
        guiaDefecto.setCategoria("Metal");
        System.out.println("Categoría tras dato inválido (esperado 'Sin clasificar'): " + guiaDefecto.getCategoria());

        // equals() y hashCode()
        System.out.println("\nEQUALS Y HASHCODE");
        System.out.println("¿guiaVidrio.equals(guiaMismoId)? (esperado true): " + guiaVidrio.equals(guiaMismoId));
        System.out.println("¿guiaDefecto.equals(guiaVidrio)? (esperado false): " + guiaDefecto.equals(guiaVidrio));
        System.out.println("hashCode guiaVidrio: " + guiaVidrio.hashCode() + " | hashCode guiaMismoId: " + guiaMismoId.hashCode());
        System.out.println("---------------------------------");
    }
}