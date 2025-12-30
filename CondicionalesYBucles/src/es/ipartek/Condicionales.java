package es.ipartek;

public class Condicionales {

    public static void main(String[] args) {

        int t = 10;  // T del agua

        boolean congelada = t < 0;


        // En la condiciónd e un IF pueden ir diferentes elementos:
        // 1. Expresión condicional ( t < 0 )
        // 2. Un valor lógico ( boolean )
        // 3. LLamada a un método que retorne un valor lógico

        System.out.println("Congelada = " + congelada);

        // Condicional de 1 rama
        if (congelada) {
            // Bloque se ejecuta si la condición es cierta
            System.out.println("El agua está congelada");
        }
        // Se ejecutará independientemente de la condicional
        System.out.println("Hola");

        // Condicional de 2 ramas
        if (t < 0) {
            // Se ejecuta si la condición es cierta
            System.out.println(" Está congelada");
        } else {
            // Se ejecuta si la condición es falsa
            System.out.println("Está líquida");
        }



    }
}
