package es.ipartek;

public class Primitivos {
    public static void main(String[] args) {

        //Declaración
        boolean correcto;
        //Asignación
        correcto = true;

        //Declaración y asignación
        //Tipos primitivos numéricos entero
        //Long 64bits
        long numeroLargo = 1200L;
        //Entero 32bits
        int numero = 20;
        //Short 16bits
        short numero2 = 100;
        //Byte 0-255
        byte numero3 = 20;


        //Tipos decimales
        float decimalSimple = 10.5f;
        double decimalDoble = 10.5;
        float decimalCient = 10e-1f;

        //Caracter
        char letra = 'A';
        char escape = '\n';
        char tabulador = '\t';  // tabulador
        char caracterU = '\u0020';  // unicode

        //Booleano
        boolean activo = true;
        // int a= 10;
        // int b = 20;
        // activo = (a == b);

        //Conversiones implícitas
        // byte --> short --> int --> long
        int a = 10;
        long b = a;
        // float -> double
        float x = 10.5f;
        double y = x;

        //Conversiones explícitas
        // long -> int -> short -> byte
        short c = (short)a;

        char caracter = 50;

    }

}
