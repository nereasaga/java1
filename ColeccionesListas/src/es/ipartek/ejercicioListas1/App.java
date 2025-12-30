package es.ipartek.ejercicioListas1;

import java.time.LocalDate;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        GestorTareas gestor = new GestorTareas();

        gestor.agregar(new Tarea("T 1", 1, LocalDate.of(2025, 6, 23)));
        gestor.agregar(new Tarea("T 2", 3, LocalDate.of(2025, 6, 26)));
        gestor.agregar(new Tarea("T 3", 2, LocalDate.of(2025, 6, 20)));

        gestor.mostrarPorFecha();
        gestor.mostrarPrioridad();
        gestor.eliminar("T 3");
        System.out.println("Mostrar tras eliminar T 3");
        gestor.mostrarPrioridad();


    }

}
