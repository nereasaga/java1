package es.ipartek.poo.asociaciones.ejercicioAsociaciones2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class OrdenCompra {
    private String descripcion;
    private LocalDate fecha;
    private Cliente cliente;
    private Producto[] productos;

    public OrdenCompra(String descripcion) {
        this.descripcion = descripcion;
        this.fecha = LocalDate.now();
        this.productos = new Producto[] {};
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

//    public void anadirProducto(Producto producto) {
//        int count = 0;
//        for (int i = 0; i < productos.length && count < 1; i++) {
//            if (productos[i] == null) {
//                productos[i] = producto;
//                count++;
//            }
//        }
//    }

    public void anadirProductos(Producto[] productos) {
        this.productos = productos;
    }

    public int getImporte() {
        int importeTotal = 0;
        for (Producto producto : this.productos) {
            if (producto != null) importeTotal += producto.getPrecio();
        }
        return importeTotal;
     }

     public String mostrarDatos() {
         DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
         StringBuilder sbr = new StringBuilder();
         sbr.append("\nDescripción: " + this.descripcion);
         sbr.append("\nFecha: " + formateador.format(this.fecha));
         if (cliente != null) {
             sbr.append("\nDatos cliente: \n" + cliente.obtenerDatos());
         } else {
             sbr.append("\nNo hay datos \n");
         }
         if (this.productos.length > 0) {
             for (Producto producto : this.productos) {
                 if (producto != null) {
                     sbr.append(producto.obtenerDatos());
                 }else {
                     sbr.append("\nNo hay productos");
                 }
             }
             sbr.append(String.format("\nImporte: %d", this.getImporte()));
         }
         return sbr.toString();
     }
}
