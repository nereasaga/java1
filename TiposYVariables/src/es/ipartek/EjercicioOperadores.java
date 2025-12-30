package es.ipartek;

import java.util.Scanner;

public class EjercicioOperadores {
    public static void main(String[] args) {

        // Aplicación solicita un valor numérico entero
        // Aplicación muestra tres mensajes:
        // "El agua está helada" (sí/no)
        // "El agua está líquida" (sí/no)
        // "El agua está hirviendo" (sí/no)

        Scanner scr = new Scanner(System.in);
        System.out.println("Escribe un número: ");
        int grados = Integer.parseInt(scr.nextLine());
        boolean helada = (grados <= 0);
        boolean liquida = (grados > 0) && (grados < 100);
        boolean hirviendo = (grados >= 100);
        System.out.println("El agua está helada: " + ((helada) ? "sí" : "no"));
        System.out.println("El agua está liquida: " + ((liquida) ? "sí" : "no"));
        System.out.println("El agua está hirviendo: " + ((hirviendo) ? "sí" : "no"));

        // System.out.println((helada) ? "El agua está helada" : (liquida) ? "El agua está líquida" : "El agua está hirviendo");
    }
}
