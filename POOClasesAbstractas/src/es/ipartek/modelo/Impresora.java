package es.ipartek.modelo;

public class Impresora {

    // Polimorfismo puro.
    // El metodo imprimir() de la clase Impresora admite como argumento objetos de cualquier clase que
    // implemente el intefaz IImprimible ( no importe lo que represente la clase )
    public void imprimir( IImprimible objeto  ) {
        objeto.imprimir();
    }

}
