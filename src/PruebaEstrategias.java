public class PruebaEstrategias {
    public static void main(String[] args) {
        EstrategiaEnvio estandar = new EnvioEstandar();
        EstrategiaEnvio express = new EnvioExpress();
        EstrategiaEnvio internacional = new EnvioInternacional();

        double peso_prueba = 5.0;

        System.out.println("Bienvenido al Sistema de Pruebas Estrategicas\n");
        System.out.println("Peso de prueba: " + peso_prueba + "Kg\n");
        System.out.println("Simulación de Costos:");
        System.out.println("Estandár: $" + estandar.calcularCosto(peso_prueba));
        System.out.println("Express: $" + express.calcularCosto(peso_prueba));
        System.out.println("internacional: $" + internacional.calcularCosto(peso_prueba));
    }
}
