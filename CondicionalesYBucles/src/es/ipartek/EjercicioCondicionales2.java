package es.ipartek;

import java.util.Scanner;

public class EjercicioCondicionales2 {
    public static void main(String[] args) {

        // Crea app que solicite al usuario un importe y una forma de pago
        // (M) Metálico
        // (V) Visa
        // (C) Mastercard
        // Si usuario paga con Visa se le aplica un 2% de descuento, o del 5% si importe mayor de 1000€
        // Si paga con Mastercard 3%
        // Si paga en metálico 0.5%
        // Si no indica ninguna de las formas de pago indicadas se muestra mensaje de error

        String pago;
        float importe;
        double importeFinal = 0;
        boolean error = false;

        Scanner scr = new Scanner(System.in);
        System.out.println("Introduce un importe");
        importe = Float.parseFloat(scr.nextLine());
        System.out.println("Introduce una forma de pago: \"M\" para metálico, \"V\" para Visa y \"C\" para Mastercard");
        pago = scr.nextLine();
        switch (pago) {
            case "M": {
                importeFinal = importe * 0.995;
            }
            ;
            break;
            case "V": {
                if (importe >= 1000) {
                    importeFinal = importe * 0.95;
                } else {
                    importeFinal = importe * 0.98;
                }
                // importeFinal = (importe >= 1000) ? importe * 0.95 : importe * 0.98;
            }
            ;
            break;
            case "C": {
                importeFinal = importe * 0.97;
            }
            ;
            break;
            default: {
                System.out.println("Error");
                error = true;
            }
        }
        // Si ha indicado modo de pago válido
        if (!error) {
            System.out.printf("El importe a pagar es %.2f \n", importeFinal);
        }
    }
}
