package es.ipartek;

import es.ipartek.modelo.*;

public class App {
    public static void main(String[] args) {

        Linea objLinea = new Linea("LIN1",
                20.4f,
                4.56f,
                "rojo",
                120.0);
        System.out.println(objLinea.calcularLongitud());

        Rectangulo objRectangulo = new Rectangulo(
                "RECT1",
                20.4f,
                4.56f,
                "rojo",
                120.0,
                90.0);
        System.out.println(objRectangulo.calcularLongitud());
        System.out.println("Area: " + objRectangulo.calcularArea());

        Circulo objCirculo = new Circulo(                "RECT1",
                20.4f,
                4.56f,
                "rojo",
                120.0f);
        System.out.println(objCirculo.calcularLongitud());
        System.out.println("Area: " + objCirculo.calcularArea());

        // Polimorfismo de asignacion -> Un array de tipo Figura nos permite encapsular
        // objetos de cualquier clase que herede de Figura.
        // Restriccion, sólo podemos invocar a los métodos y propiedades definidos en la clase FIGURA
        Figura[] figuras = new Figura[] {
                objLinea, objCirculo, objRectangulo
        };
        for( Figura fig : figuras) {
            System.out.println(fig.calcularLongitud());
        }

        // Polimorfismo de asignacion -> Un array de tipo ISuperficieMedible nos permite encapsular
        // objetos de cualquier clase que implemente ( o herede de otra clase que implemente ) el interfaz
        ISuperficieMedible[] medibles = {
                objCirculo, objRectangulo
        };
        for( ISuperficieMedible medible: medibles) {
            System.out.println( medible.calcularArea());
        }

        DocumentoFechado objDocFechado = new DocumentoFechado("CabeceraFec", "CuerpoFec", "PieFec");
        DocumentoFirmado objDocFirmado = new DocumentoFirmado("CabeceraFir", "CuerpoFir", "PieFir", "Jhonson");

        // Polimorfismo puro.
        // El metodo imprimir() de la clase Impresora admite como argumento objetos de cualquier clase que
        // implemente el intefaz IImprimible ( no importe lo que represente la clase )
        Impresora impresora = new Impresora();
        impresora.imprimir(objLinea);
        impresora.imprimir(objRectangulo);
        impresora.imprimir(objCirculo);
        impresora.imprimir(objDocFechado);
        impresora.imprimir(objDocFirmado);








    }
}
