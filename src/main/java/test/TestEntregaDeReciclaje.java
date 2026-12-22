package test;

import Dominio.EntregaDeReciclaje;
import Dominio.EstadoAcopio;
import Dominio.LugarDeAcopio;
import Dominio.Sector;
import Dominio.UsuarioDelHogar;
import java.util.Date;

public class TestEntregaDeReciclaje {

    public void probarEntrega() {
        UsuarioDelHogar cliente = new UsuarioDelHogar(
                "Kevin Galeas", "kevin@mail.com", "0991234567",
                "Quito Norte", "pass1234", "Activo"
        );

        LugarDeAcopio lugar = new LugarDeAcopio(
                "Punto Eco Norte",
                "Av. Amazonas y Naciones Unidas",
                Sector.LA_CAROLINA,
                "Lunes a Sábado 08:00 - 17:00",
                "Plástico, Vidrio, Papel",
                EstadoAcopio.DISPONIBLE
        );

        EntregaDeReciclaje entrega = new EntregaDeReciclaje(
                "Vidrio",
                15.5,
                new Date(),
                "Botellas limpias y separadas",
                cliente,
                lugar
        );

        System.out.println("TEST ENTREGA DE RECICLAJE");
        System.out.println("ID: " + entrega.getIdEntrega());
        System.out.println("Material: " + entrega.getTipoDeMaterial());
        System.out.println("Peso (kg): " + entrega.getPesoEnKg());
        System.out.println("Fecha: " + entrega.getFechaDeEntrega());
        System.out.println("Observaciones: " + entrega.getObservaciones());
        System.out.println("Cliente: " + entrega.getCliente().getNombresYApellidos());
        System.out.println("Lugar de acopio: " + entrega.getLugar().getNombreDelCentroDeAcopio());
        System.out.println("Pago generado automáticamente:\n" + entrega.consultarPago());

        entrega.setTipoDeMaterial("Plástico");
        entrega.setPesoEnKg(10.0);
        System.out.println("\nEntrega actualizada (pago recalculado):\n" + entrega);
        System.out.println("---------------------------------");
    }
}