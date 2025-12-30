package es.ipartek.ejercicioExcepciones2.modelo;

import es.ipartek.ejercicioExcepciones2.excepciones.MaterialYaPrestadoException;
import es.ipartek.ejercicioExcepciones2.excepciones.PrestamoInexistenteException;
import es.ipartek.ejercicioExcepciones2.excepciones.PrestamoRepetidoException;

import java.util.ArrayList;

public class Usuario {
    protected int idUsuario;
    protected String nombre;
    protected ArrayList<IPrestable> elementosPrestados;

    public Usuario(int idUsuario, String nombre) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.elementosPrestados = new ArrayList<>();
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void tomarPrestado( IPrestable obj ) throws MaterialYaPrestadoException, PrestamoRepetidoException {
        if (!obj.estaPrestado()) {
            obj.prestar();
            elementosPrestados.add(obj);
        } else if (obj.estaPrestado() && !elementosPrestados.contains(obj)) {
            throw new MaterialYaPrestadoException();
        } else if (elementosPrestados.contains(obj)) {
            throw new PrestamoRepetidoException();
        }

    }

    public void devolverPrestamo(IPrestable obj) throws PrestamoInexistenteException {
        if (elementosPrestados.contains(obj)) {
            obj.devolver();
            elementosPrestados.remove(obj);
        } else {
            throw new PrestamoInexistenteException();
        }
    }

    public String mostrarPrestamos() {

        return elementosPrestados.toString();
    }
}
