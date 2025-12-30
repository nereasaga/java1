package es.ipartek.repositorio;

import es.ipartek.modelo.Entidad;
import es.ipartek.modelo.IMedible;

import java.util.ArrayList;

public class ContenedorGenerico<T extends Entidad & IMedible> {

    private ArrayList<T> datos = new ArrayList<>();

    public void registrar(T objeto) {
        datos.add(objeto);
    }

    public T find(Integer id) {
        for (T obj:datos) {
            if (obj.getId() == id) return obj;
        }
        return null;
    }

    public T maximo() {
        T maximo = null;
        for (T obj : datos) {
            if (maximo == null) {
                maximo = obj;
            } else {
                maximo = (obj.getMedida() > maximo.getMedida() ? obj : maximo);
            }
        }
        return maximo;
    }

}
