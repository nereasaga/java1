package es.ipartek.ejercicioListas1;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class GestorTareas {

    private List<Tarea> listaTareas;

    public GestorTareas() {
        this.listaTareas = new ArrayList<>();
    }

    public void agregar(Tarea t) {
        listaTareas.add(t);
    }

    public void eliminar(String nombre) {
        /*for (Tarea t : listaTareas) {
            if (t.getNombre().contentEquals(nombre)) listaTareas.remove(t);
        }*/
        this.listaTareas.removeIf(tarea -> tarea.getNombre().equalsIgnoreCase(nombre));
    }

    public void mostrarPrioridad() {
        ArrayList<Tarea> copia = new ArrayList<>(this.listaTareas);
        Collections.sort(copia);
        copia.forEach(System.out::println);
    }

    public void mostrarPorFecha() {
        ArrayList<Tarea> copia = new ArrayList<>(this.listaTareas);
        // 1
        // copia.sort((o1, o2) -> o1.getFecha().compareTo(o2.getFecha()));
        // 2
        copia.sort(Comparator.comparing(Tarea::getFecha));
        copia.forEach(System.out::println);
    }

    public Tarea[] arrayPrioridad(int prioridad) {
        List<Tarea> tareasPrioridad = new ArrayList<>();

        this.listaTareas.forEach(t -> {
            if (t.getPrioridad() == prioridad) {
                tareasPrioridad.add(t);
            }
        });
       /* for (Tarea tarea : listaTareas) {
            if (tarea.getPrioridad() == prioridad) {
                tareasPrioridad.add(tarea);
            }
        }*/
        return tareasPrioridad.toArray(new Tarea[0]);
    }


    public Tarea[] arrayDescripcion(String palabra) {
        List<Tarea> tareasDescripcion = new ArrayList<>();

        for (Tarea tarea : listaTareas) {
            if (tarea.getNombre().contains(palabra)) {
                tareasDescripcion.add(tarea);
            }
        }
        return tareasDescripcion.toArray(new Tarea[0]);
    }


}
