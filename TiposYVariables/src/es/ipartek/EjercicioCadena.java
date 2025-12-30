package es.ipartek;

import java.util.Scanner;

public class EjercicioCadena {
    public static void main(String[] args) {

        // Solicitar al usuario su DNI "12345678X", y muestre el número y la letra por separado

        String numero;
        int cifra;
        char letra;
        String dni;
        int longitud;

        Scanner scr = new Scanner(System.in);
        System.out.println("Introduce tu DNI: ");
        dni = scr.nextLine();
        longitud = dni.length();

        // Comprobar que la longitud sea 9
        if (longitud == 9) {
            numero = dni.substring(0, 8);
            System.out.println(numero);

            cifra = Integer.parseInt(numero);
            letra = dni.charAt(longitud-1);
            System.out.println("El número de tu DNI es " + cifra + " y la letra es " + letra);

            // Calcular la letra
            String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
            int modulo = cifra % 23;
            char letraValida = letras.charAt(modulo);
            System.out.println((letra == letraValida) ?
                    "La letra " + letra + " es válida" :
                    "La letra " + letra + " no es válida. La letra válida es: " + letraValida);
        } else {
            System.out.println("El DNI no tiene la longitud correcta.");
        }


    }
}
