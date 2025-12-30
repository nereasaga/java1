package es.ipartek.repositorio;

import es.ipartek.modelo.Paquete;

import java.util.ArrayList;

public class ContenedorPaquetes {

    private ArrayList<Paquete> datos = new ArrayList<>();

    public void registrar(Paquete paquete) {
        this.datos.add(paquete);
    }

    public Paquete find(Integer id) {
        Paquete paquete = null;
        for (Paquete obj : datos) {
            if (obj.getId() == id) return obj;

        }
        return paquete;
    }

    public Paquete maximo() {
        Paquete maximo = null;
        for (Paquete obj: datos) {
            if (maximo == null) {
                maximo = obj;
            } else {
                maximo = (obj.getMedida() > maximo.getMedida() ? obj : maximo);
            }
        }
        return maximo;
    }

}
