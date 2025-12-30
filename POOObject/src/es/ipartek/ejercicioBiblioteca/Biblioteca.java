package es.ipartek.ejercicioBiblioteca;

import java.util.ArrayList;

public class Biblioteca {

    // Declarando
    ArrayList<Libro> lista;

    public Biblioteca() {
        // Instanciar la lista
        this.lista = new ArrayList<Libro>();
    }

    public boolean agregarLibro( Libro libro ) {
        // Comprobamos si existe
        if ( !this.lista.contains(libro) )
        {
            // Añadimos
            this.lista.add(libro);
            return true;
        } else return false;
    }

    public void retirarLibro( Libro libro ) {
        // Retiramos
        this.lista.remove(libro);
    }

    public String obtenerListado() {
        StringBuilder sbr = new StringBuilder();
        for( Libro libro : lista ) {
            sbr.append(libro.toString() + "\n");
        }
        return sbr.toString();
    }

}
