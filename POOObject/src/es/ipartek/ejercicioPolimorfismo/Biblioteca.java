package es.ipartek.ejercicioPolimorfismo;

import java.util.ArrayList;

public class Biblioteca {
    // Declaración
    ArrayList<Libro> lista;

    public Biblioteca() {
        // Instanciación lista para almacenar libros ( o sus subclases)
        this.lista = new ArrayList<>();
    }

    public boolean agregarLibro(Libro libro) {
        if (!this.lista.contains(libro)){
            this.lista.add(libro);
            return true;
        } else {
            return false;
        }
    }

    public void retirarLibro(Libro libro) {
        this.lista.remove(libro);
    }

    public String obtenerListado() {
        StringBuilder sbr = new StringBuilder();
        for (Libro libro : this.lista) sbr.append(libro + "\n");
        return sbr.toString();
    }

}
