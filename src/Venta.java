public class Venta {
    private DatosPersonales comprador;
    private Localidad localidad;

    public Venta (DatosPersonales comprador, Localidad localidad){
        this.comprador = comprador;
        this.localidad = localidad;

    }

    public boolean validarEspacio(){
        if (localidad.getVendidos() >= localidad.getCapacidad()){
        return false;
    }
    return true;
    }

    public int calcularBoletosAVender() {
       int boletosSolicitados = comprador.getCantidadBoletos();
       int boletosDisponible = localidad.getCapacidad() - localidad.getVendidos();
       if (boletosSolicitados > boletosDisponible){
        return boletosDisponible;
       }
       return boletosSolicitados;

    }

    public boolean validarPresupuesto(){

        double total = calcularBoletosAVender() * localidad.getPrecio();

        if (comprador.getPresupuesto() >= total) {
        return true;
        }

        return false;
    }

    public void realizarVenta(){
        if (validarEspacio()){
            if (validarPresupuesto()){
                int cantidad = calcularBoletosAVender();
                localidad.venderBoletos(cantidad);
            }
        }
    }

    

}