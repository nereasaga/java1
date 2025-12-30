package es.ipartek.ejercicioConjuntos2;

import es.ipartek.ejercicioConjuntos1.ConsoleHelper;

import java.util.TreeSet;

public class App {
    public static void main(String[] args) {
        String nombre;
        Aula aula1 = new Aula();
        Aula aula2 = new Aula();

        System.out.println("Aula 1: ");
        do {
            nombre = ConsoleHelper.pedirCadena("Introduzca un nombre");
            aula1.agregar(nombre);
        } while (ConsoleHelper.pedirBoolean("¿Desea continuar?"));


        System.out.println("Aula 2: ");
        do {
            nombre = ConsoleHelper.pedirCadena("Introduzca un nombre");
            aula2.agregar(nombre);
        } while (ConsoleHelper.pedirBoolean("¿Desea continuar?"));

        System.out.println("Aulas combinadas:");
        Aula combinadas = Aula.combinar(aula1, aula2);
        combinadas.forEach(System.out::println);
        System.out.println("Repetidos:");
        Aula repetidos = Aula.duplicados(aula1, aula2);
        repetidos.forEach(System.out::println);


    }
}
