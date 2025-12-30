package es.ipartek;

public class Bloques {
    public static void main(String[] args) {

        // En cada bloque tenermos acceso tanto a las variables declaradas dentro de ese nivel como
        // en niveles superioes.
        // Pero no tenemos acceso a las variables declaradas en niveles inferiores
        // 1. nivel
        int a = 10;

        {
            // 2. nivel
            int b = 20;
            {
                // 3. nivel
                int c = 30;
                System.out.println(a);
                System.out.println(b);
                System.out.println(c);
            }
            System.out.println(a);
            System.out.println(b);
            // C no es visible porque está en un nivel inferior
            // System.out.println(c);
        }
        // B y C no son visibles porque están en niveles inferiores
        System.out.println(a);
        // System.out.println(b);
        // System.out.println(c);

    }
}
