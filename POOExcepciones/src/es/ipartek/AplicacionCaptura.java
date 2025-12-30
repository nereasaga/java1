package es.ipartek;

import java.util.Arrays;
import java.util.Scanner;

public class AplicacionCaptura {
    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        int[] valores = {0, 0, 0, 0, 0};
        int valor;
        int indice;

        try {
            System.out.println("Indica un valor a insertar:");
            valor = Integer.parseInt(scr.nextLine());
            System.out.println(valor/0);
            System.out.println("Indica una posición a insertar:");
            indice = Integer.parseInt(scr.nextLine());

            valores[indice] = valor;
            System.out.println("Valor insertado");
            System.out.println(Arrays.toString(valores));
        } catch ( NumberFormatException e) {
            System.out.println("Se ha introducido un valor no numérico");
        } catch ( IndexOutOfBoundsException e) {
            System.out.println("El índice indicado está fuera de la longitud del array");
        } catch (Exception e) { // Capturando todas las excepciones
            System.out.println("Se ha producido un error");
            System.out.println(e.getMessage());
            System.out.println(e.getClass().toString());
        } finally {
            System.out.println("Fin del programa");
        }

    }
}
