public class EnvioInternacional extends Envio {
   
    private double impuestoAduana;

    public EnvioInternacional(String codigo, String destino, double costoBase, double impuestoAduana) {
        super(codigo, destino, costoBase);
        this.impuestoAduana = impuestoAduana;
    }

    public double getImpuestoAduana() {
        return impuestoAduana;
    }

    public void setImpuestoAduana(double impuestoAduana) {
        this.impuestoAduana = impuestoAduana;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Impuesto de Aduana: " + impuestoAduana);
        System.out.println("Costo Total:$ " + (getCostoBase() + impuestoAduana));
    }
    
}
