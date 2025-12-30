package es.ipartek.poo.sobrecarga;

public class App {
    public static void main(String[] args) {

        Gato obj = new Gato("Mikus", "Miau");
        System.out.println(obj.getNombre());
        System.out.println(obj.getSonido());

        // Emite sonido predeterminado
        obj.maulla();
        // Emite sonido predeterminado 10 veces
        obj.maulla(10);
        // Emite el sonido indicado como argumento
        obj.maulla("marramiau");
        // Emite el sonido indicado como argumento 5 veces
        obj.maulla("Marramiau", 5);

    }
}
