public class EnvioFragil implements EstrategiaEnvio{
    private static final double TARIFA_FRAGIL = 5.00;
    private static final double CARGO_MANEJO_ESPECIAL = 8.00;

    @Override
    public double calcularCosto(double pesoKg) {
        return (TARIFA_FRAGIL * pesoKg) + CARGO_MANEJO_ESPECIAL;
    }

    @Override
    public boolean esRecargoUnico() {
        return true;
    }
}
