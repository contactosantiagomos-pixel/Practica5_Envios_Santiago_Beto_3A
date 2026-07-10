public class EnvioExpress implements EstrategiaEnvio {
    private static final double TARIFA_EXPRESS = 4.50;
    private static final double CARGO_MANEJO_PRIORITARIO = 3.00;

    @Override
    public double calcularCosto(double pesoKg) {
        return (TARIFA_EXPRESS * pesoKg) + CARGO_MANEJO_PRIORITARIO;
    }

    @Override
    public boolean esRecargoUnico() {
        return true;
    }
}
