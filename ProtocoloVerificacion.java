class ProtocoloVerificacion {
    public void ejecutar() {
        identificarZona();
        verificarSensores();
        generarReporte();
    }

    protected void identificarZona() {
        System.out.println("   ➤ Identificando zona afectada...");
    }

    protected void verificarSensores() {
        System.out.println("   ➤ Verificando estado de sensores...");
    }

    protected void generarReporte() {
        System.out.println("   ➤ Generando reporte final...");
    }
}
