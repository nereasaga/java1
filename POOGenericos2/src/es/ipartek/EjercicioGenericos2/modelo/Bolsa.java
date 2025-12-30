package es.ipartek.EjercicioGenericos2.modelo;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Bolsa<T extends Producto> implements IBolsaRepositorio<T> {
    private ArrayList<T> bolsa = new ArrayList<>();

    @Override
    public void agregar(T elemento) throws PesoException, CapacidadException {
        if (bolsa.size() < 5 && (calcularPeso()+elemento.getPeso()) <= 20) {
            bolsa.add(elemento);
        } else if (bolsa.size()>= 5) {
            throw new CapacidadException();
        } else if ((calcularPeso()+ elemento.getPeso() > 20)) {
            throw new PesoException();
        }
    }

    @Override
    public T[] listado(Class<T> tipo) {
        T[] array = (T[]) Array.newInstance(tipo, bolsa.size());
        return bolsa.toArray(array);
    }

    @Override
    public double calcularPeso() {
        double pesoFinal = 0;
        for (T prod: bolsa) {
            pesoFinal += prod.getPeso();
        }
        return pesoFinal;
    }

    @Override
    public double calcularImporte() {
        double precioFinal = 0;
        for (T prod: bolsa) {
            precioFinal += prod.getPrecio();
        }
        return precioFinal;
    }

    @Override
    public T obtenerMasPesado() {
        if (this.bolsa.size() == 0) return null;
        T max = null;
        for (T obj: bolsa) {
            if (max == null) {
                max = obj;
            } else {
                max = (obj.getPeso() > max.getPeso() ? obj : max);
            }
        }
        return max;
    }

    @Override
    public T obtenerMasCaro() {
        if (this.bolsa.size() == 0) return null;
        T max = null;
        for (T obj: bolsa) {
            if (max == null) {
                max = obj;
            } else {
                max = (obj.getPrecio() > max.getPrecio() ? obj : max);
            }
        }
        return max;
    }
}
