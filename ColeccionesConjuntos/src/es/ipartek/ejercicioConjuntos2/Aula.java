package es.ipartek.ejercicioConjuntos2;

import com.sun.source.util.Trees;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Consumer;

public class Aula implements Iterable<String>{
    Set<String> aula;

    public Aula() {
        this.aula = new TreeSet<>();
    }

    private Aula( Set<String> datos ) {
        this.aula = datos;
    }

    public boolean agregar(String alumno) {
        return aula.add(alumno);
    }

    public boolean eliminar(String alumno) {
        return aula.remove(alumno);
    }

    public static Aula combinar(Aula a1, Aula a2) {
        Set<String> combinado = new TreeSet<>(a1.aula);
        combinado.addAll(a2.aula);
        return new Aula( combinado );
    }

    public static Aula duplicados(Aula a1, Aula a2) {
        Set<String> duplicados = new TreeSet<>(a1.aula);
        duplicados.retainAll(a2.aula);
        return new Aula(duplicados);
    }

    @Override
    public Iterator iterator() {
        return aula.iterator();
    }
}
