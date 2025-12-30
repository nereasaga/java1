package es.ipartek;

import java.util.Scanner;

public class BucleWhile {
    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        final String PASS = "Ipartek";
        String clave;

        System.out.println("Introduce la contraseña: ");
        clave = scr.nextLine();


        while (!clave.equals(PASS)) {
            System.out.println("Clave errónea. Vuelve a intentarlo.");
            clave = scr.nextLine();
        }
        System.out.println("Clave ok");

    }
}
