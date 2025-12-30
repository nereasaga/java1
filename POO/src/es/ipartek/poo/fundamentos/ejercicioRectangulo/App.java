package es.ipartek.poo.fundamentos.ejercicioRectangulo;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        float altura;
        float base;

        System.out.println("Introduce una altura");
        altura = Float.parseFloat(scr.nextLine());
        System.out.println("Introduce una base");
        base = Float.parseFloat(scr.nextLine());

        Rectangulo rect3 = new Rectangulo(base, altura);
        System.out.println(rect3.mostrar());

        Rectangulo rect = new Rectangulo(10, 20);
        System.out.println(rect.mostrar());

        Rectangulo rect2 = new Rectangulo(10, 10);
        System.out.println(rect2.mostrar());
    }
}
