package es.ipartek;

public class Operadores {
    public static void main(String[] args) {

        int a;
        int b;
        int c;
        int r;
        float fr;
        boolean ok;

        // Asignación
        a = 10;
        b = 20;

        // Aritméticos
        // El tipo de resultado se corresponde con el tipo más preciso de los operandos empleados

        // Suma
        r = a + b;
        // Resta
        r = a - b;
        // Multiplicación
        r = a * b;
        // División
        r = a / b;      // Si dividimos enteros el resultado será un entero y perdemos los decimales
        fr = (float)a / b;  // Siempre devuelve expresión del tipo más específico
        // Módulo
        r = a % b;

        // Combinados (operador=)
        a = a + 1;
        a += 1;     // a = a + 1;

        a = a - 5;
        a -= 5;     // a = a - 5;

        a %= 2;     // 0 si var es par o 1 si var es impar

        // Unarios
        a++;     // Incrementar valor de "a" en 1
        a--;

        a = 10;
        b = a++;        //Notación postfija --> asignación / incremento
        System.out.println(a);
        System.out.println(b);


        a = 10;
        b = ++a;        // Notación prefija --> incremento / asignación
        System.out.println(a);
        System.out.println(b);

        // Relacionales
        ok = a > b;
        ok = a < b;
        ok = a >= b;
        ok = a <= b;
        ok = a == b;
        ok = a != b;

        // Lógicos
        ok = (a >= 0) && (a <= 5);      // Conjunción AND   (cortocircuito -- primero que sea falso corta evaluciaón)
        ok = (a == 2) || (a == 5);      //Disyunción OR     (primero que sea cierto corta evaluación)
        ok = !((a >= 0) && (a <= 5));       // Negación !   --- Iniverte la lógica

        boolean activo = false;
        boolean preparado = true;
        ok = activo && preparado;

        // Validar un num entero entre 0 y 10 y multiplo de 2
        int x = 10;
        boolean enRango = (x >= 0) && (x <= 10);
        boolean esPar = (x % 2) == 0;

        // Expresión condicional compleja
        ok = (x >= 0) && (x <= 10) && ((x % 2) == 0);
        // Expresión condicional simplificada
        ok = enRango && esPar;

        // Operadores lógicos no cortocircuito  -  Combinación bit a bit
        c = a & b;
        int lectura = 1;        // 0x000001
        int escritura = 2;      // 0x000010
        int estado1 = lectura | escritura;       // 0x00011
        int estado2 = lectura & escritura;      // 0x000000

        // Ternario
        // resultado = (exprCondicional) ? valorAsignadoSiCierto : valorAsignadoSiFalso;
        boolean active = true;
        String estado;

        if (active == true) {
            estado = "funcionando";
        } else {
            estado = "No funcionando";
        }

        estado = (active) ? "funcionando" : "No funcionando";



    }
}
