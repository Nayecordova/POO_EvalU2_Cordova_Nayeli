import java.util.Locale;

public class ServicioCorrectivo extends ServicioBase {
    private double tarifaBase;
    private int horasManoObra;
    private double costoPorHora;

    public ServicioCorrectivo(String codigo, String descripcion, double tarifaBase,
                              int horasManoObra, double costoPorHora) {
        super(codigo, descripcion, tarifaBase);
        this.tarifaBase = tarifaBase >= 0 ? tarifaBase : 0.0;
        this.horasManoObra = horasManoObra >= 0 ? horasManoObra : 0;
        this.costoPorHora = costoPorHora >= 0 ? costoPorHora : 0.0;
    }

    @Override
    public double calcularCosto() {
        return tarifaBase + (horasManoObra * costoPorHora);
    }

    @Override
    public String obtenerResumen() {
        return super.obtenerResumen() + " (Correctivo) $" + String.format(Locale.US, "%.2f", calcularCosto());
    }
}