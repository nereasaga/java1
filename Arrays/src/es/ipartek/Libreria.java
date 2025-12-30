package es.ipartek;

import java.util.Arrays;

public class Libreria {
    public static void invertir(int[] valores) {
        int[] valoresCopia = valores.clone();
        int idx = 0;
        for (int i = valores.length -1 ; i >= 0 ; i--) {
            valores[idx] = valoresCopia[i];
            idx++;
        }
    }
     // Retorna la posición de la primera aparición del valor buscado en el array valores
    // Si no existe retorna -1
    public static int buscar(int[] valores, int buscado) {
        int pos = -1;
        for (int i = 0 ; i < valores.length && pos == -1 ; i++) {
            int valor = valores[i];
            if (valor == buscado) {
                pos = i;
            }
        }
        return pos;
    }
    // Retorna true si el valor buscado está en el array
    public static boolean existe(int[] valores, int buscado) {
        int[] valoresCopia = valores.clone();
        Arrays.sort(valoresCopia);
        return (Arrays.binarySearch(valores, buscado) >= 0);
//        return buscar(valores, buscado) >= 0;

    }
    // Retorna el num de apariciones de "buscado" en array valores
    public static int recuento(int[] valores, int buscado) {
        int count = 0;
        for (int v : valores) {
            if (v == buscado) count++;
        }
        return count;
    }
    // Retornar la posición del valor más grande presente en el array valores
    public static int obtenerPosMax(int[] valores) {
        int[] valoresCopia = valores.clone();
        Arrays.sort(valoresCopia);
        int valMax = valoresCopia[valoresCopia.length -1];
        return buscar(valores, valMax);
    }
    // Retornar posición del valor más pequeño
    public static int obtenerPosMin(int[] valores) {
        int[] valoresCopia = valores.clone();
        Arrays.sort(valoresCopia);
        int valMin = valoresCopia[0];
        return buscar(valores, valMin);
    }

    public static void main(String[] args) {
        int[] valores = {10, 20, 30, 40, 50, 30};
        System.out.println("Buscar:");
        System.out.println(buscar(valores, 30));
        System.out.println(buscar(valores, 100));
        System.out.println("Existe: ");
        System.out.println(existe(valores, 10));
        System.out.println(existe(valores, 100));
        System.out.println("Recuento:");
        System.out.println(recuento(valores, 30));
        System.out.println(recuento(valores, 100));
        System.out.println("Valor Max:");
        System.out.println(obtenerPosMax(valores));
        System.out.println("Valor Min:");
        System.out.println(obtenerPosMin(valores));
        System.out.println("Invertir:");
        int[] valoresCopia = valores.clone();
        invertir(valoresCopia);
        System.out.println(Arrays.toString(valores));
        System.out.println(Arrays.toString(valoresCopia));


    }

}
