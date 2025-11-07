import java.util.Vector;
import java.util.Enumeration;

class SensorHumedad {
    private Vector observadores = new Vector();

    public void registrar(ObservadorHumedad obs) {
        observadores.addElement(obs);
    }

    public void notificarCambio() {
        System.out.println("\n🔔 Cambio detectado en la humedad del suelo...");
        for (Enumeration e = observadores.elements(); e.hasMoreElements();) {
            ((ObservadorHumedad) e.nextElement()).alerta();
        }
    }
}
