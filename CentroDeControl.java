class CentroDeControl extends ProtocoloVerificacion implements ObservadorHumedad {
    public void alerta() {
        System.out.println("🧠 Centro de Control - Protocolo de verificación iniciado:");
        ejecutar();
    }

    
    protected void verificarSensores() {
        System.out.println("   ➤ Analizando datos de humedad en tiempo real...");
    }
}
