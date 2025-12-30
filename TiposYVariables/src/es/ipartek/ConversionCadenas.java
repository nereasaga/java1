package es.ipartek;

public class ConversionCadenas {
    public static void main(String[] args) {
        //Declaración cadena
        String nombre = "Nerea";
        String nombre2 = nombre;
        nombre = "Paco";

        // Se mantienen los nombres

        // Conersion string a entero
        String valor = "105";
        int numero = Integer.parseInt(valor);
        System.out.println(numero + 1);

        // Conversion de tipo primitivo a cadena
        String valorNumero = String.valueOf(numero);


    }
}
