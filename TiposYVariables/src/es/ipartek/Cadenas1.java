package es.ipartek;

import java.sql.SQLOutput;

public class Cadenas1 {

    public static void main(String[] args) {


        // tipo por valor
        int x = 10;

        // DECLARACION DE CADENAS
        // tipo por referencia
        String nombre;
        nombre = "Pedro";
        nombre = new String("Pedro");

        // CONCATENACION ( los string son inmutables y genera un string nuevo ) =============
        String saludo = "Hola";
        //System.out.println(saludo + " " + nombre);
        saludo = saludo + " Pedro";
        //System.out.println(saludo);

        // STRINGS SON INMUTABLES
        String mensaje = "";
        mensaje = mensaje.concat("Hola ").concat("estamos ").concat("aprendiendo Java");
        //System.out.println();

        // COMPARACION =============================================================
        // Comparacion con == compara las referencias NO los valores.
        /*
        // Dos variables de instancia referencia a una cadena
        String identificador1 = new String("Pedro");
        // Asignando las dos variables de instancia a la misma referencia.
        String identificador2 = identificador1;

        System.out.println(System.identityHashCode(identificador1));
        System.out.println(System.identityHashCode(identificador2));
        // Comparar referencias
        System.out.println(identificador1 == identificador2);           // TRUE
        */

        // 2 variables de instancia referenciando a 2 cadenas
        String identificador1 = new String("Pedro");
        String identificador2 = new String("Pedro");

        System.out.println(System.identityHashCode(identificador1));
        System.out.println(System.identityHashCode(identificador2));

        // Comparar referencias ==
        //System.out.println("Comparacion con == ");
        //System.out.println(identificador1 == identificador2);           // TRUE

        // Comparar por valor equals()
        //System.out.println("Comparacion con equals()");
        //System.out.println(identificador1.equals(identificador2));

        // STRINBUILDER = Equivale a un String pero dinámico.
        StringBuilder sbr = new StringBuilder();
        sbr.append("Hola ").append("a todos").append(" estamos en Java");
        //System.out.println("Salida StringBuilder");
        //System.out.println(sbr);

        String cadena1 = "HOLA";
        String cadena2 = "hola";
        // Equals -> CASE SENSITIVE
        //System.out.println("EQUALS()");
        //System.out.println(cadena1.equals(cadena2));                // false

        //System.out.println("EQUALSIGNORECASE()");
        // EqualsIgnoreCase -> NO CASE SENSITIVE
        //System.out.println(cadena1.equalsIgnoreCase(cadena2));      // true

        // CARACTERES DE ESCAPE
        // \n -> SALTO DE LINEA
        String m = "Hola\na todos\nen Java";
        System.out.println(m);
        // \t -> TABULACION
        String m2 = "Hola\tJava\tMiercoles";
        System.out.println(m2);
    }
}
