package es.ipartek.ejercicioEstaticos1;

public class App {

    public static void main(String[] args) {

        int num = ConsoleHelper.pedirEntero("Indica un num:");
        System.out.println("Número: " + num);

        int num2 = ConsoleHelper.pedirEntero("Indica un num entre 0 y 10:", 0, 10);
        System.out.println("Número entre 1 y 10: " + num2);

        float decimal = ConsoleHelper.pedirDecimal("Introduce un decimal:");
        System.out.println("Decimal: " + decimal);

        String nombre = ConsoleHelper.pedirCadena("Introduce un nombre:");
        System.out.println("Nombre: " + nombre);

        boolean continuar = ConsoleHelper.pedirBoolean("¿Continuar? (si/no)");
        System.out.println("¿Continuar?: " + (continuar ? "si" : "no"));


    }
}
