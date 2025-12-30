package es.ipartek.poo.fundamentos.ejercicioEstudiante;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        /*
        Solicitar nombre, apellido, 3 calificaciones -> mostrar promedio y si aprobado
         */
        Scanner scr = new Scanner(System.in);
        String nombre;
        String matricula;
        double calificacion1;
        double calificacion2;
        double calificacion3;

        System.out.println("Introduce el nombre");
        nombre = scr.nextLine();
        System.out.println("Introduce la matricula");
        matricula = scr.nextLine();
        System.out.println("Introduce la calificación de la 1ª evaluación");
        calificacion1 = Double.parseDouble(scr.nextLine());
        System.out.println("Introduce la calificación de la 2ª evaluación");
        calificacion2 = Double.parseDouble(scr.nextLine());
        System.out.println("Introduce la calificación de la 3ª evaluación");
        calificacion3 = Double.parseDouble(scr.nextLine());

        Estudiante est1 = new Estudiante(nombre, matricula);
        est1.setCalificacion(1, calificacion1);
        est1.setCalificacion(2, calificacion2);
        est1.setCalificacion(3, calificacion3);

        System.out.println("El estudiante " + (est1.isAprobado() ? "ha aprobado " : "no ha aprobado ") + "y su nota media es " + est1.promedio());

    }
}
