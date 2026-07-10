public class EnvioInternacional implements EstrategiaEnvio {
    private static final double TARIFA_INTERNACIONAL = 6.00;
    private static final double CARGO_ADUANA_SEGURO = 10.00;

    @Override
    public double calcularCosto(double pesoKg) {
        return (TARIFA_INTERNACIONAL * pesoKg) + CARGO_ADUANA_SEGURO;

    }

    @Override
    public boolean esRecargoUnico() {
        return true;
    }
}
