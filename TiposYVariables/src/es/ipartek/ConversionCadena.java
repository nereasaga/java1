package es.ipartek;

public class ConversionCadena {

    public static void main(String[] args) {

        // Declaración de una cadena
        String valor = "gfdgeg";

        // Conversion de cadena a tipo primitivo
        int numero = Integer.parseInt(valor);
        System.out.println(numero + 1);

        // Conversion a tipo primitivo a cadena
        String valornumero = String.valueOf(numero);



    }

}
