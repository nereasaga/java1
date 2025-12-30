package es.ipartek.ejercicioEnum1;

import java.util.Random;
import java.util.Scanner;

public class App {

    public static Jugada pedirJugada( Scanner scr) {
        String respuesta;
        Jugada jugada;
        do {
            try {
                System.out.println("Introduce una jugada: piedra/papel/tijera");
                jugada = Jugada.valueOf(scr.nextLine().trim().toUpperCase());
                return jugada;
            } catch ( IllegalArgumentException ex ) {
                System.out.println("Error");
            }
        } while ( true);
    }

    public static Jugada jugadaRandom () {
        Random aleatorio = new Random();
        int alea = aleatorio.nextInt(0, Jugada.values().length);

        return Jugada.values()[alea];
    }

    public static void main(String[] args) {


        Scanner scr = new Scanner(System.in);

        System.out.println("HUMANO ");
        Jugada humano = pedirJugada( scr );
        System.out.println("ORDENADOR ");
        Jugada ordenador = jugadaRandom();
        System.out.println(ordenador);

        if (humano == ordenador) {
            System.out.println("Empate");
        } else if(humano.vence(ordenador)) {
            System.out.println("Gana el humano");
        } else {
            System.out.println("Gana el ordenador");
        }

    }
}
