import Figuras.Circulo;
import Figuras.Cuadrado;
import Operaciones.Calculadora;
import zoologico.Animal;
import zoologico.Arana;
import zoologico.Gato;
import zoologico.Perro;
import Ejercicioenclase.Empleado;
import Ejercicioenclase.EmpleadoAsalariado;
import Ejercicioenclase.EmpleadoPorHoras;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Ejercicios con polimorfismo"));
    Calculadora c1 = new Calculadora();

    System.out.printf("\nLa suma de 10 + 23 es %d", c1.suma(10,23) );
    System.out.printf("\nLa suma de 10 + 23 + 10 es %d", c1.suma(10,23,10) );

    int[] numeros = {3, 9, 5, 10, 12, 1, 20, 60};
    System.out.printf("\nLa suma del array es  %d", c1.suma(numeros) );
    System.out.printf("\nLa suma de 34.56 + 10.33 es %.2f", c1.suma(34.56, 10.33));

    Animal a = new Animal();
    a.hacerSonido();

    Perro p1 = new Perro();
    p1.hacerSonido();

    Gato tom = new Gato();
    tom.hacerSonido();

    Arana juzi = new Arana();
    juzi.hacerSonido();

    Cuadrado cuadrado = new Cuadrado();
    cuadrado.dibujar();

    Circulo circulo = new Circulo();
    circulo.dibujar();

    System.out.println("\n--- Array de empleados ---");
    Empleado[] empleados = new Empleado[3];
    empleados[0] = new EmpleadoAsalariado(3523.00);
    empleados[1] = new EmpleadoPorHoras(23.12, 113);
    empleados[2] = new EmpleadoAsalariado(3135.00);

    for (Empleado e : empleados) {
        e.calcularPago();
    }




}
