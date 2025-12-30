package es.ipartek;

public class Valores {
    public static void main(String[] args) {

        //Wrapper Long
        System.out.println("Límites valores entero largo");
        System.out.println(Long.MAX_VALUE);
        System.out.println(Long.MIN_VALUE);

        //Wrapper Integer
        System.out.println("Límites valores enteros");
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.SIZE); // bits
        System.out.println(Integer.BYTES);

        //Wrapper Short
        System.out.println("Límite valores short");
        System.out.println(Short.MAX_VALUE);
        System.out.println(Short.MIN_VALUE);

        //Wrapper byte
        System.out.println("Límites de bytes");
        System.out.println(Byte.MAX_VALUE);
        System.out.println(Byte.MIN_VALUE);

        // Wrapper float
        System.out.println(Float.MAX_VALUE);
        System.out.println(Float.MIN_VALUE);

        // Wrapper Double
        System.out.println(Double.MAX_VALUE);
        System.out.println(Double.MIN_VALUE);


        // Paso valor
        int a = 10;
        int b = a;      // copia

        a = 100;
        // b sigue siendo 10

        Integer numeroEntero = null;

        Integer valor = 10;
        int v = valor;

        // Formateo decimales
        float f = 1.43232f;
        float x = 1.23262f;
        System.out.printf("Valor %1.2f y %.2f", f, x);


    }
}
