public class Main {
    public static void main(String[] args) {
        SensorHumedad sensor = new SensorHumedad();

        sensor.registrar(new SistemaRiego());
        sensor.registrar(new PanelSolar());
        sensor.registrar(new CentroDeControl());

        // Simulamos un cambio de humedad en el suelo
        sensor.notificarCambio();
    }
}
