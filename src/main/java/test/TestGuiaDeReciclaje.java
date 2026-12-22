package test;

import Dominio.GuiaDeReciclaje;

public class TestGuiaDeReciclaje {

    public void probarGuiaDeReciclaje() {
        System.out.println("TEST GUÍA DE RECICLAJE");

        GuiaDeReciclaje guiaDefecto = new GuiaDeReciclaje();
        GuiaDeReciclaje guiaVidrio = new GuiaDeReciclaje("Vidrio", "Separar botellas sin tapa.");

        System.out.println("Guía por defecto:\n" + guiaDefecto);
        System.out.println("\nGuía parametrizada:\n" + guiaVidrio);

        System.out.println("\nVALIDACIÓN DE CATEGORÍA INVÁLIDA");
        guiaDefecto.setCategoria("Metal");
        System.out.println("Categoría tras dato inválido (esperado 'Sin clasificar'): " + guiaDefecto.getCategoria());

        System.out.println("\nEQUALS Y HASHCODE");
        System.out.println("¿guiaVidrio.equals(guiaVidrio)? (esperado true): " + guiaVidrio.equals(guiaVidrio));
        System.out.println("¿guiaDefecto.equals(guiaVidrio)? (esperado false): " + guiaDefecto.equals(guiaVidrio));
        System.out.println("hashCode guiaDefecto: " + guiaDefecto.hashCode() + " | hashCode guiaVidrio: " + guiaVidrio.hashCode());
        System.out.println("---------------------------------");
    }
}