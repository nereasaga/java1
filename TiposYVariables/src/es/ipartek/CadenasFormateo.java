package es.ipartek;

public class CadenasFormateo {

    public static void main(String[] args) {
        /*
        String nombre = "Pedro";
        int edad = 20;
        float altura = 1.80f;
        double cantidad = 1200.50;

        System.out.println( nombre + " tiene " + edad + " años y mide " + altura + " cm.");

        String mensaje = String.format("%s tiene %d años y mide %f en cms.", nombre, edad, altura);
        System.out.println(mensaje);
        */

        // formateo de cadenas
        String cadena = "HOLA";
        System.out.printf("[%s]\n", cadena);
        // Añade espacios a la izquierda hasta alcanzar longitud indicada
        System.out.printf("[%10s]\n", cadena);
        // Añade espacios a la derecha hasta alcanzar longitud indicada
        System.out.printf("[%-10s]\n", cadena);

        // formateo de valores enteros
        int valor = 20;
        System.out.printf("[%d]\n", valor);
        // Añade espacios a la izquierda hasta alcanzar longitud indicada
        System.out.printf("[%10d]\n", valor);
        // Añade espacios a la derecha hasta alcanzar longitud indicada
        System.out.printf("[%-10d]\n", valor);

        // formateo de valores decimales
        float decimal = 1234.123f;
        // Indicar el numero de decimales de salida
        System.out.printf("[%.2f]\n", decimal);
        // Indicar el numero de decimales y millares
        System.out.printf("[%,.2f]\n", decimal);
        // Añadir espacios a la izquierda hasta alcanzar longitud 20
        System.out.printf("[%,20.2f]\n", decimal);
        // Añadir espacios a la derecha hasta alcanzar longitud 20
        System.out.printf("[%,-20.2f]\n", decimal);

    }

}
