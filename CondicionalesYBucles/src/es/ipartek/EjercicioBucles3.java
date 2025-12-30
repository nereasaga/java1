package es.ipartek;

import java.util.Random;
import java.util.Scanner;

public class EjercicioBucles3 {
    public static void main(String[] args) {

        /* Crea una aplicación para jugar a adivinar el número secreto. Para ello el programa debe generar
        un número aleatorio entre 1 y 100. Después la aplicación debe solicitar al usuario repetidamente que
        intente adivinar el número secreto hasta conseguirlo. Para calcular el número secreto puedes emplear
        el método nextInt() de la clase Random. Consulta la ayuda de la API de Java para ver las sobrecargas del método.
https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Random.html

Para ayudar al usuario, la aplicación debe mostrar los siguientes mensajes como pista:

Si el valor dado por el usuario es mayor que el secreto debe mostrarse el mensaje "Valor grande".
Si el valor dado es además superior por 20 valores o más debe mostrarse el mensaje "Valor MUY grande".

Si el valor dado por el usuario es inferior al secreto debe mostrarse el mensaje "Valor pequeño". Si el valor dado
es además inferior por 20 valores o más debe mostrarse el mensaje "Valor MUY pequeño".
Una vez que el usuario acierte, debe mostrarse una felicitación al usuario indicándole además el número de intentos requeridos.
 */
        Scanner scr = new Scanner(System.in);
        Random aleatorio = new Random();
        int numeroSecreto = aleatorio.nextInt(1, 100);
        int intentos = 0;
        int valor;

        do {
            System.out.println("Introduce un número: ");
            valor = Integer.parseInt(scr.nextLine());
            intentos++;
            if ((valor - numeroSecreto) >= 20) {
                System.out.println("Valor MUY grande");
            } else if (valor > numeroSecreto) {
                System.out.println("Valor grande");
            } else if ((numeroSecreto - valor) >= 20 ){
                System.out.println("Valor MUY pequeño");
            } else if (valor < numeroSecreto) {
                System.out.println("Valor pequeño");
            } else {
                System.out.printf("¡Has acertado tras %d intentos!\n", intentos);
            }

        } while (valor != numeroSecreto);

    }
}
