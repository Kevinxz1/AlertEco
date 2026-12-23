import Gui.Console.Menu;
import test.TestEntregaDeReciclaje;
import test.TestGuiaDeReciclaje;
import test.TestLugarDeAcopio;
import test.TestRecolector;
import test.TestRecordatorio;
import test.TestUsuarioDelHogar;

public class Main {
    public static void main(String[] args) {
        System.out.println("zzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzz");
        System.out.println("               TEST DE MÉTODOS Y POJOS            ");
        System.out.println("zzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzz");

        TestUsuarioDelHogar pruebaUsuario = new TestUsuarioDelHogar();
        pruebaUsuario.probarUsuarioHogar();

        TestRecordatorio pruebaRecordatorio = new TestRecordatorio();
        pruebaRecordatorio.probarRecordatorio();

        TestLugarDeAcopio pruebaLugar = new TestLugarDeAcopio();
        pruebaLugar.probarLugarDeAcopio();

        TestRecolector pruebaRecolector = new TestRecolector();
        pruebaRecolector.probarRecolector();

        TestGuiaDeReciclaje pruebaGuia = new TestGuiaDeReciclaje();
        pruebaGuia.probarGuiaDeReciclaje();

        TestEntregaDeReciclaje pruebaEntrega = new TestEntregaDeReciclaje();
        pruebaEntrega.probarEntrega();

        System.out.println("zzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzz");
        System.out.println("       FIN DE TEST - Ojala y corra :(             ");
        System.out.println("zzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzz");

        Menu menu = new Menu();
        menu.iniciar();
    }
}