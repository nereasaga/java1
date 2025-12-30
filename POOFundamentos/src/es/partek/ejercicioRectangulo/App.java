package es.partek.ejercicioRectangulo;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        // Solicitar al usuario dos valores decimales, instanciar un objeto Rectángulo
        // y mostrar sus datos, su perimetro, area y si es cuadrado.
        float base;
        float alto;

        Rectangulo objRectangulo;
        //objRectangulo = new Rectangulo();

        Scanner scr = new Scanner(System.in);
        System.out.println("Indica ancho");
        base = Float.parseFloat(scr.nextLine());
        //objRectangulo.setBase(Float.parseFloat(scr.nextLine()));

        System.out.println("Indica alto");
        alto = Float.parseFloat(scr.nextLine());
        //objRectangulo.setAltura(Float.parseFloat(scr.nextLine()));

        // Instancia el objeto Rectangulo
        objRectangulo = new Rectangulo(base, alto);

        System.out.println("Area: " + objRectangulo.calcularArea());
        System.out.println("Perimetro " + objRectangulo.calcularPerimetro());
        System.out.println("Es cuadrado " + (( objRectangulo.isCuadrado())?"SI":"NO"));

        System.out.println(objRectangulo.mostrar());
    }
}

