package test;

import Dominio.Recordatorio;
import java.time.LocalDateTime;

public class TestRecordatorio {

    public void probarRecordatorio() {
        Recordatorio recordatorio = new Recordatorio(
                "Recolección de Plásticos",
                LocalDateTime.now().plusDays(3),
                "Semanal"
        );

        System.out.println("TEST RECORDATORIO");
        System.out.println("ID Recordatorio: " + recordatorio.getIdDeRecordatorio());
        System.out.println("Título actividad: " + recordatorio.getTituloActividad());
        System.out.println("Fecha y hora: " + recordatorio.getFechaYHora());
        System.out.println("Frecuencia: " + recordatorio.getFrecuencia());
        System.out.println("Notificación: " + recordatorio.notificar());

        System.out.println("\nProbando fecha pasada en setter:");
        recordatorio.setFechaYHora(LocalDateTime.now().minusDays(1));

        recordatorio.setFrecuencia("Quincenal");
        System.out.println("\nRecordatorio actualizado:\n" + recordatorio);
        System.out.println("-------------------------");
    }
}