import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        Localidad localidad1 = new Localidad(EnumLocalidad.LOCALIDAD1,100);
        Localidad localidad5 = new Localidad(EnumLocalidad.LOCALIDAD5, 500);
        Localidad localidad10 = new Localidad(EnumLocalidad.LOCALIDAD10, 1000);
        SistemaAleatorio sistema = new SistemaAleatorio();

        DatosPersonales comprador = null;
        int opcion = 0;

        while (opcion != 6){
            System.out.println("The Eras Tour");
            System.out.println("1. Nuevo comprador");
            System.out.println("2. Nueva Solicitud de boletos");
            System.out.println("3. Consultar Disponibilidad de los Boletos");
            System.out.println("4. Consultar Disponibilidad individual");
            System.out.println("5. Reporte de caja");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion){
                case 1:
                    System.out.println("Ingrese su nombre");
                    String nombre = scanner.nextLine();
                    System.out.println("Ingrese su email: ");
                    String email = scanner.nextLine();
                    System.out.println("Ingrese la cantidad de boletos: ");
                    int cantidadBoletos = scanner.nextInt();
                    System.out.println("Ingrese el presupuesto");
                    double presupuesto = scanner.nextDouble();
                    scanner.nextLine();

                    comprador = new DatosPersonales(nombre, email, cantidadBoletos, presupuesto);

                    System.out.println("Los registros han sido guardados correctamente");

                break;
                case 2:
                    if(comprador == null){
                        System.out.println("Primero debe ingresar un comprador.");
                        break;
                    }
                    int ticket = sistema.generarTicket();
                    System.out.println("Su ticket es:" + ticket);

                    if (sistema.ticketValido()){
                        EnumLocalidad tipo = sistema.asignarLocalidad();
                        Localidad localidadSelecionada = null;
                        
                        switch(tipo){

                            case LOCALIDAD1:
                                localidadSelecionada = localidad1;
                                break;
                            case LOCALIDAD5:
                                localidadSelecionada = localidad5;
                                break;
                            case LOCALIDAD10:
                                localidadSelecionada = localidad10;
                                break;
                        }

                        Venta venta = new Venta(comprador, localidadSelecionada);
                        venta.realizarVenta();
                    }else{
                        System.out.println("El ticket no fue seleccionado para comprar.");
                        
                    }
                 
                    break;
                case 3:
                    System.out.println("LOCALIDAD 1");
                    System.out.println("Vendidos: " + localidad1.getVendidos());
                    System.out.println("Disponibles: " + (localidad1.getCapacidad() - localidad1.getVendidos()));

                    System.out.println();

                    System.out.println("LOCALIDAD 5");
                    System.out.println("Vendidos: " + localidad5.getVendidos());
                    System.out.println("Disponibles: " + (localidad5.getCapacidad() - localidad5.getVendidos()));

                    System.out.println();

                    System.out.println("LOCALIDAD 10");
                    System.out.println("Vendidos: " + localidad10.getVendidos());
                    System.out.println("Disponibles: " + (localidad10.getCapacidad() - localidad10.getVendidos()));
                    break;
                case 4:

                    System.out.print("Ingrese el tipo de localidad que desea consultar (1, 5 o 10): ");
                    int opcionLocalidad = scanner.nextInt();

                    switch(opcionLocalidad){

                        case 1:
                            System.out.println("Disponibles: " + (localidad1.getCapacidad() - localidad1.getVendidos()));
                            break;

                        case 5:
                            System.out.println("Disponibles: " + (localidad5.getCapacidad() - localidad5.getVendidos()));
                            break;

                        case 10:
                            System.out.println("Disponibles: " + (localidad10.getCapacidad() - localidad10.getVendidos()));
                            break;

                        default:
                            System.out.println("Localidad no válida.");
                    }
                    break;
                case 5:
                    double total = 0;

                    total += localidad1.getVendidos() * localidad1.getPrecio();
                    total += localidad5.getVendidos() * localidad5.getPrecio();
                    total += localidad10.getVendidos() * localidad10.getPrecio();

                    System.out.println("Total recaudado: $" + total);
                    break;
                case 6:
                    System.out.println("Gracias por utilizar el programa.");
                    break;
                default:
                    System.out.println("Opción no válida");
                    
            }

        }

        scanner.close();
    }
}