package es.ipartek.ejercicioEmpleados;

public class App {


    public static void mostrarSalario( Empleado obj ) {
        System.out.println(obj.calcularSalario());
    }

    public static void main(String[] args) {

        Empleado[] plantilla = new Empleado[] {
                new EmpleadoTiempoCompleto("Joe", 1200.0f, 300.0f),
                new EmpleadoPorHoras("Will", 1250.0f, 20, 20.0f),
                new EmpleadoVentas("Mike", 1000.0f, 50, 10.0f )
        };

        for( Empleado empleado : plantilla ) {
            System.out.println("Salario base: " + empleado.calcularSalario());
            System.out.println(empleado.toString());
        }

        //Empleado obj = new Empleado();

    }

}
