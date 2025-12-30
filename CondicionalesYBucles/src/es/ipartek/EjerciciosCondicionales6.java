package es.ipartek;

import java.util.Scanner;

public class EjerciciosCondicionales6 {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        String password;
        System.out.println("Indica la clave: ");
        password = scr.nextLine();

        boolean longitudOk = password.length() == 8;

        //char primerCaracter = password.charAt(0);
        boolean primeraLetraMayuscula = password.length() > 0 && Character.isUpperCase(password.charAt(0));

        //char ultimaCaracter = password.charAt( password.length()-1 );
        boolean ultimoDigito = password.length() > 0 && Character.isDigit( password.charAt(password.length()-1) );

        boolean contieneCaracterValidos = password.contains("#") || password.contains("$") ||
                password.contains("*");

        boolean contieneEspacios = password.contains(" ");

        if ( !longitudOk ) {
            System.out.println("La longitud no es valida ");
        }
        if ( !primeraLetraMayuscula ) {
            System.out.println("La primera letra no es mayuscula");
        }
        if ( !ultimoDigito ) {
            System.out.println("El ultimo caracter no es un digito");
        }
        if ( !contieneCaracterValidos) {
            System.out.println("No contiene $, #, *");
        }
        if ( contieneEspacios ) {
            System.out.println("Tiene espacios en blanco");
        }
        if ( longitudOk && primeraLetraMayuscula && ultimoDigito && contieneCaracterValidos && !contieneEspacios) {
            System.out.println("La cadena es valida");
        }

    }
}
