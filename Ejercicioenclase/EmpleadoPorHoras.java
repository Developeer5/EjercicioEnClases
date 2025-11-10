package Ejercicioenclase;

public class EmpleadoPorHoras extends Empleado{
    private final double tarifaPorHora;
    private final int horasTrabajadas;

    public EmpleadoPorHoras(double tarifaPorHora, int horasTrabajadas) {
        this.tarifaPorHora = tarifaPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }
    @Override
    public double calcularPago() {
        double pago = tarifaPorHora * horasTrabajadas;
        System.out.println("Pago por horas: $" + pago);
        return pago;
    }
}
