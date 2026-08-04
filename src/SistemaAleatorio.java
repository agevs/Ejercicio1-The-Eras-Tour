import java.util.Random;
public class SistemaAleatorio{
    private int ticket;
    private int a;
    private int b;

    public SistemaAleatorio(){
        this.ticket = 0;
        this.a = 0;
        this.b = 0;
    }

    public int generarNumero(){
        Random random = new Random();
        return random.nextINT(15000) + 1;
    }

    public int generarTicket(){
        ticket = generarNumero();
        return ticket;

    }
    
    public boolean ticketValido(){
        int a;
        int b;

        if (a < b){
            menor = a;
            mayor = b;
        }else{
            menor = b;
            mayor a;
        }
        if (ticket >= menor && ticket <= mayor){
            return true;
        }
        return false;
    }

    public EnumLocalidad asignarLocalidad(){

    }

    
    
    
    }