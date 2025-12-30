package es.ipartek;

import java.util.Scanner;

public class EjercicioCondicionales5 {

    public static void main(String[] args) {

        /* Crea una aplicación que permite a un usuario adquirir un entrada de cine. La
        aplicación debe solicitar al usuario varios datos:

Selecciona sesión de Mañana/Tarde --> Mañana son 5€ y tarde son 6€
Selecciona butaca normal o VIP  --> La butaca VIP incrementa la entrada 1€
Selecciona BEBIDA / paolomitas pequeñas / palomitas grandes --> La BEBIDA son 0.25€ más,
las palomitas pequeñas 0.75€ y las palomitas grandes 1.50€.
La aplicación debe mostrar al final las opciones seleccionadas y el precio final de la entrada. */

        String sesion;
        String tipo;
        String comida;
        final float PALOMITASG = 1.5f;
        final float PALOMITASP = 0.75f;
        final float BEBIDA = 0.25f;
        float precio = 0;


        Scanner scr = new Scanner(System.in);
        System.out.println("Selecciona sesión de mañana o tarde");
        sesion = scr.nextLine().trim();
        System.out.println("Selecciona butaca normal o VIP");
        tipo = scr.nextLine().trim();
        System.out.println("Introduce si quiere BEBIDA, palomitas grandes o palomitas pequeñas");
        comida = scr.nextLine().trim();

        if (sesion.equalsIgnoreCase("mañana")) {
            precio += 5;
        } else if (sesion.equalsIgnoreCase("tarde")) {
            precio += 6;
        } else {
            System.out.println("Introduce un valor válido");
        }

        if (tipo.equalsIgnoreCase("VIP")) {
            precio += 1;
        } else if (tipo.equalsIgnoreCase("normal")) {
            precio = precio;
        } else {
            System.out.println("Introduce un valor válido");
        }

        if (comida.equalsIgnoreCase("Bebida")) {
            precio += BEBIDA;
        } else if (comida.equalsIgnoreCase("palomitas grandes")) {
            precio += PALOMITASG;
        } else if (comida.equalsIgnoreCase("palomitas pequeñas")){
            precio += PALOMITASP;
        } else {
            System.out.println("Introduce un valor válido");
        }

        System.out.printf("Ha elegido la sesión de %s, con butaca %s, %s y el precio es de %.2f€\n", sesion, tipo, comida, precio);



        /* if (comida.contains("B") && comida.contains("G") && comida.contains("P") ) {
            precio += palomitasG + palomitasP + BEBIDA;
        } else if (comida.contains("B") && comida.contains("P")) {
            precio += BEBIDA + palomitasP;
        } else if (comida.contains("B") && comida.contains("G")) {
            precio += BEBIDA + palomitasG;
        } else if (comida.contains(.)) {

        } */


    }
}
