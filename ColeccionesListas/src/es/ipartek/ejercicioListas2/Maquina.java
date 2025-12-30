package es.ipartek.ejercicioListas2;

import java.util.LinkedList;

public class Maquina {
    private LinkedList<Comando> listaC;
    private LinkedList<Comando> listaBorrados;
    private Comando ultimo;

    public Maquina(LinkedList<Comando> listaC) {
        this.listaC = listaC;
    }

    public void agregar(Comando c) {
        listaC.addLast(c);
        listaBorrados.clear();
    }

    public void deshacer() {
        if (!listaC.isEmpty()) {
            ultimo = listaC.pollLast();
            listaBorrados.addLast(ultimo);
        } else {
            System.out.println("No se puede deshacer");
        }

    }

    public void rehacer() {
        if (!listaBorrados.isEmpty()) {
            ultimo = listaBorrados.pollLast();
            listaC.addLast(ultimo);
        } else {
            System.out.println("No se puede rehacer");
        }
    }

    public Comando[] envio() {
        if (!listaC.isEmpty()) {
            return listaC.toArray(new Comando[0]);
        } else {
            return null;
        }
    }
}
