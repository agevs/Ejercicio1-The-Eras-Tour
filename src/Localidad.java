public class Localidad {
    private EnumLocalidad tipo;
    private double precio;
    private int capacidad;
    private int vendidos;

    public Localidad(EnumLocalidad tipo, double precio){
    this.tipo = tipo;
    this.precio = precio;
    this.capacidad = 20;
    this.vendidos = 0;
    }

    public EnumLocalidad getTipo(){
    return tipo;
    }

    public double getPrecio(){
    return precio;
    }

    public int getCapacidad(){
    return capacidad;
    }

    public int getVendidado(){
    return vendidos;
    }

    public void venderBoletos(int cantidad){
        vendidos += cantidad;

    }
}
