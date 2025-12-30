package es.ipartek;

import java.util.Arrays;
import java.util.Scanner;

public class EjercicioCadena3 {

    /*
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        String dominio;
        String[] fragmentos;

        System.out.println("Indica el dominio: ");
        dominio = scr.nextLine();

        fragmentos = dominio.split("\\.");
        System.out.println(Arrays.toString(fragmentos));

        // Comprobar si empieza por www
        String primerParte = fragmentos[0];
        boolean hayWWW = primerParte.equals("www");
        System.out.println(( hayWWW == true ) ? "Hay www" : "No hay www");
        /*
        if ( hayWWW == true) {
            System.out.println("Hay wwww");
        } else {
            System.out.println("No hay www");
        }
        */
        /*
        // Obtener la extension al final
        int numFragmentos = fragmentos.length;      // cantidad fragmentos
        String extension = fragmentos[ numFragmentos-1 ];
        System.out.println("La extension es: " + extension );
    }
*/

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        String dominio;
        System.out.println("Indica el dominio: ");
        dominio = scr.nextLine();

        // Comprobar si empieza www
        boolean tieneWWW = dominio.startsWith("www");
        System.out.println("Tiene www?: " + tieneWWW);

        // Localizar ultimo punto
        int posUltimoPunto = dominio.lastIndexOf('.');
        String extension = dominio.substring(posUltimoPunto);
        System.out.println("La extension es: " + extension);
    }



}
