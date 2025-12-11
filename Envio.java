public class Envio{
    private String codigo;
    private String destino ;
    private double costoBase;

    public Envio(String codigo, String destino, double costoBase) {
        this.codigo = codigo;
        this.destino = destino;
        this.costoBase = costoBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDestino() {
        return destino;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }
    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }
    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Destino: " + destino);
        System.out.println("Costo Base: " + costoBase);
    }
}