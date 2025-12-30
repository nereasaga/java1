package es.ipartek.ejercicioExcepciones2;

import es.ipartek.ejercicioExcepciones2.excepciones.MaterialYaPrestadoException;
import es.ipartek.ejercicioExcepciones2.excepciones.PrestamoInexistenteException;
import es.ipartek.ejercicioExcepciones2.excepciones.PrestamoRepetidoException;
import es.ipartek.ejercicioExcepciones2.modelo.*;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        Usuario mike = new Usuario(123, "Mike");
        Usuario elvin = new Usuario(456, "Elvin");

        Revista revista1 = new Revista("Revistita", 2009, 42);
        Revista revista2 = new Revista("Revistaza", 2015, 72);

        Libro libro1 = new Libro("Librito", 1992, "Nerea");
        Libro libro2 = new Libro("Librazo", 1994, "Vlad");

        Tesis tesis = new Tesis("Tesis", 2022, "Neuro");

        Material[] biblioteca = new Material[] {revista1, revista2, libro1, libro2, tesis};

        try {
            mike.tomarPrestado(revista1);
            mike.tomarPrestado(revista2);
            mike.tomarPrestado(libro1);
            elvin.tomarPrestado(libro2);
            elvin.tomarPrestado(revista1);
            mike.devolverPrestamo(revista1);
            elvin.tomarPrestado(revista1);
            elvin.devolverPrestamo(libro1);
        } catch (MaterialYaPrestadoException e) {
            System.out.println(e.getMessage());
        } catch (PrestamoRepetidoException e) {
            System.out.println(e.getMessage());
        } catch (PrestamoInexistenteException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Listado préstamos Mike:");
        System.out.println(mike.mostrarPrestamos());
        System.out.println("Listado préstamos Elvin:");
        System.out.println(elvin.mostrarPrestamos());

        System.out.println("Listado de biblioteca: ");
        for (Material material: biblioteca) {
            System.out.println(material);
            if (material instanceof IPrestable objPrestable) {
                System.out.println("Está prestado: "+ objPrestable.estaPrestado());
            }
        }




    }
}
