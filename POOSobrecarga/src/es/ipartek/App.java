package es.ipartek;

public class App {

    public static void main(String[] args) {

        Gato obj1 = new Gato("Mikus");
        System.out.println(obj1.getNombre());
        System.out.println(obj1.getSonido());


        // Emite el sonido predeterminado
        obj1.maulla();
        // Emite el sonido predeterminado 10 veced
        obj1.maulla(10);
        // Emite el sonido como argumento
        obj1.maulla("marramiau");
        // Emite el sonido indicado como argumento el numero veces dada
        obj1.maulla("marramiau", 5);
    }

}
