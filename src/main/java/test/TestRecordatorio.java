package test;

import Dominio.Recordatorio;
import java.time.LocalDateTime;

public class TestRecordatorio {

    public void probarRecordatorio() {
        Recordatorio recordatorio = new Recordatorio(
                1,
                "Recolección de Plásticos",
                LocalDateTime.of(2026, 11, 20, 8, 30),
                "Semanal"
        );

        System.out.println("TEST RECORDATORIO");
        System.out.println("ID Recordatorio: " + recordatorio.getIdDeRecordatorio());
        System.out.println("Título actividad: " + recordatorio.getTituloActividad());
        System.out.println("Fecha y hora: " + recordatorio.getFechaYHora());
        System.out.println("Frecuencia: " + recordatorio.getFrecuencia());

        recordatorio.setFrecuencia("Quincenal");
        System.out.println("\nRecordatorio actualizado:\n" + recordatorio);
        System.out.println("-------------------------");
    }
}