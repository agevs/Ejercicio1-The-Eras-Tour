import java.util.Scanner;
public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        Localidad localidad1 = new Localidad(EnumLocalidad.LOCALIDAD1,100);
        Localidad localidad5 = new Localidad(EnumLocalidad.LOCALIDAD5, 500);
        Localidad localidad10 = new Localidad(EnumLocalidad.LOCALIDAD10, 1000);
        SistemaAleatorio sistema = new DatosPersonales();

        int opcion = 0;

        while (opcion != 6){
            
            System.out.println("The Eras Tour");
            System.out.println("1. Nuevo comprador");
            System.out.println("2. Nueva Solicitud de boletos");
            System.out.println("3. Consultar Disponibilidad de los Boletos");
            System.out.println("4. Consultar Disponibilidad individual");
            System.out.println("5. Reporte de caja");
            System.out.println("6. Salir");

        }




    }
}