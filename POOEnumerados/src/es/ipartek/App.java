package es.ipartek;

import java.util.Scanner;

public class App {

    public static int sumatorio(int[] valores) {
        int r = 0;
        for (int v : valores) r+=v;
        return r;
    }



    public static void main(String[] args) {

        Persona p = new Persona("Mike", EstadoCivil.SEPARADO);

        EstadoCivil estado = EstadoCivil.SOLTERO;
        System.out.println(estado.toString());


        Scanner scr = new Scanner(System.in);
        System.out.println("Indícame tu nombre: ");
        String nombre = scr.nextLine();
        EstadoCivil estado2 = EstadoCivil.SOLTERO;
        boolean error = true;
        do {
            try {
                System.out.println("Indícame tu estado civil: ");
                estado2 = EstadoCivil.valueOf(scr.nextLine().trim().toUpperCase());
                error = false;
            } catch (IllegalArgumentException e) {
                System.out.println("Estado no válido");
            }
        } while (error);

        Persona p2 = new Persona("Miko", estado2);

        System.out.println(p.pagarImpuesto(100));



    }
}
