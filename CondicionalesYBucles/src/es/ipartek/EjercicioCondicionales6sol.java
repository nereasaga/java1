package es.ipartek;

import java.util.Scanner;

public class EjercicioCondicionales6sol {

    /*
    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);

        System.out.println("Indica la contraseña a validar");
        String cadena = scr.nextLine().trim();
        char primeraLetra = cadena.charAt(0);
        char ultimaLetra = cadena.charAt(cadena.length()-1);

        if ( cadena.length() != 8 ) {
            System.out.println("La longitud es incorrecta");
        } else if ( !Character.isUpperCase(primeraLetra) ) {
            System.out.println("La primera letra no es una mayuscula");
        } else if ( !Character.isDigit(ultimaLetra)) {
            System.out.println("La ultima letra no es un digito");
        } else if ( !cadena.contains("#") && !cadena.contains("$") && !cadena.contains("*")) {
            System.out.println("La clave no contiene ·, *, $");
        } else if ( cadena.contains(" ")) {
            System.out.println("La cadena contiene espacios en blanco");
        } else {
            System.out.println("La contraseña es valida");
        }

    }
*/

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);

        System.out.println("Indica la contraseña a validar");
        String cadena = scr.nextLine().trim();
        char primeraLetra = cadena.charAt(0);
        char ultimaLetra = cadena.charAt(cadena.length()-1);

        if ( cadena.length() != 8 ) {
            System.out.println("La longitud es incorrecta");
        } else if ( !Character.isUpperCase(primeraLetra) ) {
            System.out.println("La primera letra no es una mayuscula");
        } else if ( !Character.isDigit(ultimaLetra)) {
            System.out.println("La ultima letra no es un digito");
        } else if ( !cadena.contains("#") && !cadena.contains("$") && !cadena.contains("*")) {
            System.out.println("La clave no contiene ·, *, $");
        } else if ( cadena.contains(" ")) {
            System.out.println("La cadena contiene espacios en blanco");
        } else {
            System.out.println("La contraseña es valida");
        }
    }
}