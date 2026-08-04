public class Venta {
    private DatosPersonales comprador;
    private Localidad localidad;

    public Venta (DatosPersonales comprador, Localidad localidad){
        this.comprador = comprador;
        this.localidad = localidad;

    }

    public boolean ValidarEspacio(){
        if (localidad.getVendidos() >= localidad.getCapacidad()){
        return false;
    }
    return true;
    }

    public int calcularBoletosAVender() {
       int boletosSolicitados = comprador.getCantidadBoletos();
       int boletosDisponible = localidad.getCapacidad() - localidad.getVendidos();
       if (boletosDisponible > boletosSolicitados){
        return boletosDisponible;
       }
       return boletosSolicitados;

    }

    public boolean validarPresupuesto(){
        double presupuesto = comprador.getPresupuesto();
        double precio = localidad.getPrecio();

        if (presupuesto >= precio){
            return true;

        }
        return false;
    }

    public void realizarVenta(){
        if (ValidarEspacio()){
            if (validarPresupuesto()){
                int cantidad = calcularBoletosAVender();
                localidad.venderBoletos(cantidad);
            }
        }
    }

    

}