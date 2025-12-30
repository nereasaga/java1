package es.ipartek;

import java.util.Scanner;

public class EjercicioBucles6 {
    public static void main(String[] args) {
        /*  Crea una aplicación que permite al usuario repasar una tabla de multiplicar seleccionada
        aleatoriamente entre el 2 y el 10 ( la del 1 es muy simple ). La aplicación debe solicitar
        al usuario el resultado de cada multiplicación indicando si responde correctamente o no.
        Al final la aplicación debe indicar al usuario el número de aciertos y el de errores cometidos y la calificación.

Si el numero de errores es 0 : "Excelente"
Si el número de errores está entre 1 y 3 : "Correcto"
Si el número de errores es superior a 3 : "Necesita mejorar".
EXTRA: Modifica el ejercicio anterior de modo que el usuario tenga un máximo de 3 intentos
para responder a cada una de las operaciones antes de dar el resultado por no válido.

         */

        Scanner scr = new Scanner(System.in);
        int multiplo;
        int respuesta;
        int aciertos = 0;
        int errores = 0;
        int intentos = 0;

        System.out.println("Introduce el número de la tabla que quieras repasar: ");
        multiplo = Integer.parseInt(scr.nextLine());
            for (int i = 2 ; i <= 10; i++) {
                intentos = 0;
                do {
                    System.out.printf("%d * %d = \n", multiplo, i);
                    respuesta = Integer.parseInt(scr.nextLine());
                    intentos++;
                    if (respuesta != multiplo * i) System.out.println("Respuesta incorrecta");
                } while ( respuesta != ( multiplo * i ) && intentos < 3);
                if (respuesta == (multiplo * i)) {
                    System.out.println("Respuesta correcta");
                    aciertos++;
                } else {
                    System.out.println("Has agotado el número de intentos.");
                    errores++;
                }
            }


        if (errores == 0) {
            System.out.printf("Calificación: %d aciertos y %d errores. Excelente", aciertos, errores);
        } else if (errores <= 3) {
            System.out.printf("Calificación: %d aciertos y %d errores. Correcto", aciertos, errores);
        } else {
            System.out.printf("Calificación: %d aciertos y %d errores. Necesita mejorar", aciertos, errores);
        }

    }
}
