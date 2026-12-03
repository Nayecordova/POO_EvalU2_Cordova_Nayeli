import java.util.Locale;

public class ServicioPreventivo extends ServicioBase {
    private final double tarifaBase;
    private double recargoInsumos;

    public ServicioPreventivo(String codigo, String descripcion, double tarifaBase, double recargoInsumos) {
        super(codigo, descripcion, tarifaBase);
        this.tarifaBase = tarifaBase;
        this.recargoInsumos = recargoInsumos >= 0 ? recargoInsumos : 0.0;
    }

    public double getRecargoInsumos() {
        return recargoInsumos;
    }

    @Override
    public double calcularCosto() {
        return tarifaBase + recargoInsumos;
    }

    @Override
    public String obtenerResumen() {
        return super.obtenerResumen() + " (Preventivo) $" + String.format(Locale.US, "%.2f", calcularCosto());
    }
}