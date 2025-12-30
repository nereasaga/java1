package es.ipartek;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CadenasRegex {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);

        String expresion_regular = "\\d+";
        String valor = "12345dsfsdfsdf";

        // Metodo matches() que comprueba si la cadena 'valor' cumple INTEGRAMENTE la expresion regular
        // dada como argumento
        boolean ok = valor.matches(expresion_regular);
        //System.out.println( valor + " cumple la expresion regular " + expresion_regular + " = " + ok );

        // Ejemplo de validacion de valor a entero
        System.out.println("Introduzca un valor entero: ");
        valor = scr.nextLine();
        if ( valor.matches(expresion_regular) ) {
            int numero = Integer.parseInt(valor);
            System.out.println("El valor indicado fue: " + numero );
        } else {
            System.out.println("Valor no valido");
        }

        // Ejemplo de validacion de valor a float
        expresion_regular = "\\d+\\.\\d+";
        System.out.println("Introduzca un valor entero: ");
        valor = scr.nextLine();
        if ( valor.matches(expresion_regular) ) {
            float numero = Float.parseFloat(valor);
            System.out.println("El valor indicado fue: " + numero );
        } else {
            System.out.println("Valor no valido");
        }

        String frase = "Producto1 123 Producto 345 producto 456";
        // Definir el patron de la expresion regular ( Pattern )
        Pattern patron = Pattern.compile("\\d+");
        // Definir un objeto comprobacion
        Matcher comprobador = patron.matcher(frase);

        // Si la cadena frase cumple integramente con la expresion regular
        boolean comprobacion_exacta = comprobador.matches();
        System.out.println("Comprobacion extacta: " + comprobacion_exacta);

        // Obtener aquellas partes de frase que cumplen con la expresion regular
        while( comprobador.find() == true ) {
            String parte = comprobador.group();
            System.out.println("Valor encontrado: " + parte );
        }
    }
}
