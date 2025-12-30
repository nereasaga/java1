package es.ipartek;

import java.util.Scanner;

public class EjercicioBucles2 {
    public static void main(String[] args) {

        /* Crea una aplicación que solicite al usuario un código PIN. Si el usuario indica el código "0000"
        se muestra el mensaje "PIN correcto". En caso contrario, se muestra un mensaje de error "PIN incorrecto"
        y se le solicita el PIN nuevamente. Si el usuario se equivoca un máximo de 3 veces, la aplicación
        termina mostrando el mensaje "PIN Bloqueado."
         */

        Scanner scr = new Scanner(System.in);
        final String PIN = "0000";
        String clave;
        int count = 0;

        do {
            System.out.println("Introduce el PIN: ");
            clave = scr.nextLine();
            if (!clave.equals(PIN)) {
                count += 1;
                System.out.println("PIN incorrecto");
            } else {
                System.out.println("PIN correcto");
            }
        } while (!clave.equals(PIN) && count < 3);
        if (count == 3) System.out.println("PIN bloqueado");




    }

}
