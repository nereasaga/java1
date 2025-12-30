package es.ipartek.ejercicioConjuntos1;

import java.util.Set;
import java.util.TreeSet;

public class App {

    public static void main(String[] args) {
        Set<String> nombres = new TreeSet<>();
        Set<String> nombresRepes = new TreeSet<>();
        String nombre;
        boolean seguir;

        do {
            nombre = ConsoleHelper.pedirCadena("Introduzca un nombre");
            if (!nombres.add(nombre)) nombresRepes.add(nombre);
            seguir = ConsoleHelper.pedirBoolean("¿Desea continuar?");
        } while (seguir);

        System.out.println("Nombres sin repetición: ");
        nombres.forEach(System.out::println);
        System.out.println("Nombres repetidos:");
        nombresRepes.forEach(System.out::println);


    }




}
