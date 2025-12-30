package es.ipartek.ejercicioInterfacesFuncionales;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class App {

    public static void main(String[] args) {

        Predicate<Producto> tieneDescuento = producto -> producto.getPrecio() > 6;
        Function<Producto, Producto> aplicarDescuento = producto -> new Producto(producto.getNombre(), producto.getPrecio()*0.95);
        Consumer<Producto> mostrarProducto = producto -> System.out.printf("%s : %.2f\n", producto.getNombre(), producto.getPrecio());

        ArrayList<Producto> listaProductos = new ArrayList<>();
        listaProductos.add(new Producto("Zapatos", 20));
        listaProductos.add(new Producto("Camiseta", 5));
        listaProductos.add(new Producto("Pantalones", 30));
        listaProductos.add(new Producto("Calcetines", 3));
        listaProductos.add(new Producto("Pañuelo", 4));
        listaProductos.add(new Producto("Jersey", 15));

        // Proceso de datos imperativa
        System.out.println("IMPERATIVO");
        for (Producto p : listaProductos) {
            if (tieneDescuento.test(p)) {
                mostrarProducto.accept(aplicarDescuento.apply(p));
            }
        }
        // Proceso de datos funcional
        System.out.println("FUNCIONAL");
        listaProductos.stream().filter(tieneDescuento).map(aplicarDescuento).forEach(mostrarProducto);
        System.out.println("FUNCIONAL CON EXP LAMBDA");
        listaProductos.stream().filter(p -> p.getPrecio() > 6)
                .map(p -> new Producto(p.getNombre(), p.getPrecio()*0.95))
                .forEach(producto -> System.out.printf("%s : %.2f\n", producto.getNombre(), producto.getPrecio()));

    }
}
