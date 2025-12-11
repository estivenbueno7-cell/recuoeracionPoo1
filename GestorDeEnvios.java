public class GestorDeEnvios {


    Envio[] envios = new Envio[4];

    EnvioLocal envioLocal1 = new EnvioLocal("Mercadolibre1", "Cartagena",18.000 , 150);
    EnvioLocal envioLocal2 = new EnvioLocal("Mercadolibre2", "montenegro",12.000 , 20);
    EnvioInternacional envioInternacional1 = new EnvioInternacional("shein", "colombia ", 80.000, 30.000);
    EnvioInternacional envioInternacional2 = new EnvioInternacional("Temu", "Canada", 200.000, 50.000);



public void agregarEnvios() {
        envios[0] = envioLocal1;
        envios[1] = envioLocal2;
        envios[2] = envioInternacional1;
        envios[3] = envioInternacional2;
    }
    public void mostrarEnvios() {
        for (Envio envio : envios) {
            envio.mostrarInformacion();
            System.out.println("---------se esta cargando el envio----");
        }
    }
}
