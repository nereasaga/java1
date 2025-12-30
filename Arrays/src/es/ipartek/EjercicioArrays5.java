package es.ipartek;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class EjercicioArrays5 {

    public static int solicitarValor( int num ) {
        boolean ok;
        String respuesta;
        Scanner scr = new Scanner(System.in);
        do {
            System.out.printf("Introduzca valor : %d ( 1-49 ): \n", num );
            respuesta = scr.nextLine();
            ok = respuesta.matches("([1-9]|[1-4][0-9])");
            if ( !ok) {
                System.out.println("Error. Numero no valido");
            }
        } while ( !ok );
        return Integer.parseInt(respuesta);
    }

    public static void generarCombinacion( int[] combinacion) {
        Random rnd = new Random();
        int numero;
        boolean repetido;
        // Solicitar 6 valores
        for( int i = 0; i < 6; i++) {
            // Bucle de comprobacion para evitar valores repetidos
            do {
                numero = rnd.nextInt(1, 50);
                repetido = Libreria.existe(combinacion, numero);
            } while ( repetido );
            combinacion[i] = numero;
        }
        Arrays.sort(combinacion);
    }

    public static void solicitarCombinacion( int[] combinacion ) {
        int numero;
        boolean repetido;
        // Solicuitar 6 valores
        for( int i = 0; i < 6; i++) {
            // Bucle de comprobacion para evitar valores repetidos
            do {
                numero = solicitarValor(i);
                repetido = Libreria.existe(combinacion, numero);
                if (repetido) {
                    System.out.println("El valor está repetido.");
                }
            } while ( repetido );
            combinacion[i] = numero;
        }
    }

    public static int contarAciertos( int[] ganadora, int[] jugada ) {
        int aciertos = 0;
        // Obtiene cada valor de la combinacion ganadora
        for( int valor: ganadora ) {
            // Compruebo si existe en la combinacion jugada
            if ( Libreria.existe(jugada, valor) ) {
                aciertos++; // incremento aciertos
            }
        }
        return aciertos;
    }

    public static int[] obtenerAciertos( int[] ganadora, int[] jugada ) {
        int numAciertos = contarAciertos( ganadora, jugada);
        int[] aciertos = new int[ numAciertos ];
        int indxAciertos = 0;
        // Obtiene cada valor de la combinacion ganadora
        for( int valor: ganadora ) {
            // Compruebo si existe en la combinacion jugada
            if ( Libreria.existe(jugada, valor) ) {
                aciertos[ indxAciertos ] = valor;
                indxAciertos++;
            }
        }
        return aciertos;
    }

    public static void main(String[] args) {
        // ganadora
        int[] ganadora = new int[6];
        // jugada
        int[] jugada = new int[6];

        generarCombinacion(ganadora);
        System.out.println(Arrays.toString(ganadora));

        solicitarCombinacion(jugada);
        System.out.println(Arrays.toString(jugada));

        // Obtener y mostrar los numeros acertado y el numero de aciertos
        int[] aciertos = obtenerAciertos( ganadora, jugada );
        // Mostrar nº de aciertos
        System.out.printf("Se han acertado %d valores.\n", aciertos.length);
        // Mostrar valores acertados
        System.out.println("Los numeros acertados: ");
        System.out.println(Arrays.toString(aciertos));

    }
}
