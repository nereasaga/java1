package es.ipartek;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
    // cont2.setContenido(new Libro("1234", 100, "holaaa"));
        // Comic c = new Comic("1234", true, "hola", 100);
        // contComic.setContenido(c);

/*    System.out.println(cont2.getContenido().toString());

    List<Contenedor> lista = new ArrayList<>();
    lista.add(contComic);
    lista.add(contLibro);

    System.out.println(lista);*/
                // Listas de contenedores genéricos
                List<Contenedor> objetos = new ArrayList<>();

                boolean continuar = true;

                while (continuar) {
                    String tipo = "";
                    boolean tipoValido = false;

                    // Pedir tipo de objeto
                    while (!tipoValido) {
                        tipo = Teclado3.pedirTexto("¿Qué quieres introducir? (L)ibro, (C)omic, (R)evista").trim().toLowerCase();
                        if (tipo.equals("l") || tipo.equals("c") || tipo.equals("r")) {
                            tipoValido = true;
                        } else {
                            System.out.println("Opción no válida.");
                        }
                    }

                    switch (tipo) {
                        case "l":
                            String tituloL = Teclado3.pedirTexto("Introduce el título del libro:");
                            String isbnL = Teclado3.pedirTexto("Introduce el ISBN:");
                            int pagsL = Teclado3.pedirNumeroPositivo("Introduce el número de páginas:");

                            Libro libro = new Libro(isbnL, pagsL, tituloL);
                            Contenedor<Libro> contLibro = new Contenedor<>();
                            contLibro.setContenido(libro);
                            objetos.add(contLibro);
                            break;

                        case "c":
                            String tituloC = Teclado3.pedirTexto("Introduce el título del cómic:");
                            String isbnC = Teclado3.pedirTexto("Introduce el ISBN:");
                            int pagsC = Teclado3.pedirNumeroPositivo("Introduce el número de páginas:");
                            boolean esColor = Teclado3.pedirBoolean("¿Es a color?");

                            Comic comic = new Comic(isbnC, esColor, tituloC, pagsC);
                            Contenedor<Comic> contComic = new Contenedor<>();
                            contComic.setContenido(comic);
                            objetos.add(contComic);
                            break;

                        case "r":
                            String tituloR = Teclado3.pedirTexto("Introduce el título de la revista:");
                            String isbnR = Teclado3.pedirTexto("Introduce el ISBN:");
                            int pagsR = Teclado3.pedirNumeroPositivo("Introduce el número de páginas:");

                            EnumCategorias categoria = null;
                            boolean categoriaValida = false;

                            while (!categoriaValida) {
                                String catInput = Teclado3.pedirTexto("Introduce la categoría (CIENCIA, MUSICA, COCHES):").toUpperCase();
                                try {
                                    categoria = EnumCategorias.valueOf(catInput);
                                    categoriaValida = true;
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Opción no válida.");
                                }
                            }

                            Revista revista = new Revista(isbnR, pagsR, tituloR, categoria);
                            Contenedor<Revista> contRevista = new Contenedor<>();
                            contRevista.setContenido(revista);
                            objetos.add(contRevista);
                            break;
                    }

                    continuar = Teclado3.pedirBoolean("¿Quieres añadir otro elemento?");
                }

                // Mostrar resultados

                System.out.println("Lista elementos");
                System.out.println(objetos.toString());



        int totalLibros = 0;
        int totalComics = 0;
        int totalRevistas = 0;

        for (Contenedor c : objetos) {
            Object obj = c.getContenido();
            if (obj instanceof Libro) {
                totalLibros++;
            } else if (obj instanceof Comic) {
                totalComics++;
            } else if (obj instanceof Revista) {
                totalRevistas++;
            }
        }

        System.out.println("Libros: " + totalLibros);
        System.out.println("Comics: " + totalComics);
        System.out.println("Revistas: " + totalRevistas);
    }
}





