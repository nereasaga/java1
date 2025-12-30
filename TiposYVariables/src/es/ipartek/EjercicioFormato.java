package es.ipartek;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class EjercicioFormato {

    // La aplicacion solicita un nombre, un entero y una valor decimal en una cadena
    // separado por espacios en blanco =

    // Entrada:  "Pedro 12 1200.45"

    // La aplicacion no muestre:
    // |    10 esp |  10 esp  |     20 esp      |
    // |     Nombre|      edad|           moneda|
    // |      pedro|        12|         1.200,45|  ( dos decimales y separados de millares )

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        String linea;
        String nombre;
        String[] partes;
        int edad;
        float cantidad;
        String lineaFormateada;

        // Solicitamos la cadena
        System.out.println("Introduzca nombre edad y cantidad");
        linea = scr.nextLine();
        // Segmentamos la cadena
        partes = linea.split("\\s");
        // Variables separadas
        nombre = partes[0];
        edad = Integer.parseInt(partes[1]);
        cantidad = Float.parseFloat(partes[2]);

        System.out.printf("|%10s|%10s|%20s|\n", "Nombre", "Edad", "Cantidad");
        lineaFormateada = String.format("|%10s|%10d|%,20.2f|", nombre, edad, cantidad );
        System.out.println(lineaFormateada);




    }







}
