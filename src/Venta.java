public class Venta {
    private DatosPersonales comprador;
    private Localidad localidad;

    public Venta (DatosPersonales comprador, Localidad localidad){
        this.comprador = comprador;
        this.localidad = localidad;

    }


    public boolean ValidadEspacio(){
        if (localidad.getVendidos() >= localidad.getCapacidad()){
        return false;
    }
    return true;
    }

    

}