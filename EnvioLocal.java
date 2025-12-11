public class EnvioLocal extends Envio {
    private int distanciaKm;;

    public EnvioLocal(String codigo, String destino, double costoBase, int distanciaKm) {
        super(codigo, destino, costoBase);
        this.distanciaKm = distanciaKm;
    }

    public int getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("distancia en KM: " + distanciaKm);
        
    }
    
}
