package es.ipartek;

import es.ipartek.modelo.Paquete;
import es.ipartek.modelo.Producto;
import es.ipartek.repositorio.ContenedorGenerico;
import es.ipartek.repositorio.Operaciones;

public class App {
    public static void main(String[] args) {

        /*  ContenedorPaquetes contenedor = new ContenedorPaquetes();
        contenedor.registrar(new Paquete(10, 10.0, 10.0, 10.0));
        contenedor.registrar(new Paquete(5, 2.0, 4.0, 8.0));

        Paquete paqueteEncontrado = contenedor.find(10);
        System.out.println(paqueteEncontrado);

        Paquete paqueteMaximo = contenedor.maximo();
        System.out.println(paqueteMaximo);
         */

        ContenedorGenerico<Paquete> contenedor = new ContenedorGenerico<>();
        contenedor.registrar(new Paquete(10, 10.0, 10.0, 10.0));
        contenedor.registrar(new Paquete(5, 2.0, 4.0, 8.0));

        Paquete paqueteEncontrado = contenedor.find(10);
        System.out.println(paqueteEncontrado);

        Paquete paqueteMaximo = contenedor.maximo();
        System.out.println(paqueteMaximo);

        ContenedorGenerico<Producto> tienda = new ContenedorGenerico<>();
        tienda.registrar(new Producto(10, 100));
        tienda.registrar(new Producto(5, 50));

        Producto productoEncontrado = tienda.find(10);
        System.out.println(productoEncontrado);

        Producto productoGrande = tienda.maximo();
        System.out.println(productoGrande);

        Producto prod = new Producto(12, 34);
        Operaciones.visualizar(prod);


        Integer[] valores = new Integer[] {10, 20, 30};
        Operaciones.primero(valores);

        Producto obj1 = new Producto(2, 40);
        Producto obj2 = new Producto(3, 32);
        double suma = Operaciones.suma(obj1, obj2);
        System.out.println(suma);
    }
}
