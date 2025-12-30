package es.ipartek.poo.asociaciones.ejercicioAsociaciones2;

public class App {
    public static void main(String[] args) {
        Cliente clte = new Cliente("Pepe", "Lopez");

        Producto zapatos = new Producto("UUU", "Zapatos", 20);
        Producto camiseta = new Producto("III", "camiseta", 15);
        Producto pantalon = new Producto("AAA", "pantalon", 30);
        Producto jersey = new Producto("hsd", "jersey", 40);
        Producto[] array1 = new Producto[] {zapatos, camiseta, pantalon, jersey};

        OrdenCompra orden1 = new OrdenCompra("Ropa");

        orden1.setCliente(clte);
        orden1.anadirProductos(array1);

        System.out.println(orden1.getImporte());
        System.out.println(orden1.mostrarDatos());

        Producto cuchara = new Producto("ikea", "cuchara", 9);
        Producto cuchillo = new Producto("ikea", "cuchillo", 5);
        Producto tenedor = new Producto("ikea", "tenedor", 5);

        Producto[] array2 = new Producto[] {cuchara, cuchillo, tenedor};

        OrdenCompra orden2 = new OrdenCompra("cubiertos");

        orden2.setCliente(clte);
        orden2.anadirProductos(array2);

        System.out.println(orden2.getImporte());
        System.out.println(orden2.mostrarDatos());


    }
}
