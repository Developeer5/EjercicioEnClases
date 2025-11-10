package Ejercicioenclase;

public class EmpleadoAsalariado extends Empleado{
    private double salarioMensual;

    public EmpleadoAsalariado(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }
    @Override
    public double calcularPago(){
        System.out.println("Pago asalariado: $" + salarioMensual);
        return salarioMensual;
    }
}

