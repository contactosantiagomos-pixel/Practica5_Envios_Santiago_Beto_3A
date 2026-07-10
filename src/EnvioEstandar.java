public class EnvioEstandar implements EstrategiaEnvio {
    private static final double TARIFA_ESTANDAR = 2.00;

    @Override
    public double calcularCosto(double pesoKg) {
        return TARIFA_ESTANDAR * pesoKg;
    }

    @Override
    public boolean esRecargoUnico() {
        return false;
    }
}
