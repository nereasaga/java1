package es.ipartek;

public class Cadenas {
    public static void main(String[] args) {
        // Tipo por valor
        int x = 10;

        // Declaración de cadenas
        // Tipo por referencia
        String nombre = "Nerea";
        String nombre2 = new String("Nerea");


        // Concatenación (los strings son inmutables y generan un string nuevo)
        String saludo = "Hola";
        System.out.println(saludo + " " + nombre);

        saludo = saludo + " Nerea";
        System.out.println(saludo);

        String mensaje = "";
        mensaje = mensaje.concat("Hola ").concat("estamos ").concat("aprendiendo Java");

        // Comparación
        /*
        String identificador1 = new String("Nerea");
        // Asignando las dos variables de instancia a la misma referencia o misma cadena
        String identificador2 = identificador1;

        System.out.println(System.identityHashCode(identificador1));
        System.out.println(System.identityHashCode(identificador2));

        // Comparar referencias con ==
        System.out.println(identificador1 == identificador2); */

        // Dos valores de instancia referenciando a dos cadenas distintas
        String identificador1 = new String("Nerea");
        String identificador2 = new String("Nerea");

        System.out.println(System.identityHashCode(identificador1));
        System.out.println(System.identityHashCode(identificador2));
        // Comparar referencias por referencia
        System.out.println("Comparación con ==");
        System.out.println(identificador1 == identificador2);       // False
        // Comparar referencias por valor
        System.out.println("Comparación con equals()");
        System.out.println(identificador1.equals(identificador2));  // True

        // STRINGS SON INMUTABLES
        // Stringbuilder equivale a un string pero dinámico
        StringBuilder sbr = new StringBuilder();
        sbr.append("Hola ").append("a todos").append(" estamos en Java");
        System.out.println("Salida stringbuilder");
        System.out.println(sbr);

        // Comparación cadenas equalsIgnoreCase
        String cadena1 = "HOLA";
        String cadena2 = "hola";
        System.out.println("Equals " + cadena1.equals(cadena2));        // case sensitive
        System.out.println("EqualsIgnoreCase " + cadena1.equalsIgnoreCase(cadena2));


        // Caracteres de escape
        char eof = '\n';
        String mensajeEof = "Hola \\n Nerea";
        // Salto de línea
        String m = "Hola \na todos \nen Java";
        System.out.println(m);
        // Tabulacion
        String m2 = "hola \tJava\tMiercoles";
        System.out.println(m2);


    }
}
