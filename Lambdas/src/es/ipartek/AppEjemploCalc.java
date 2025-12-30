package es.ipartek;

import es.ipartek.aritmetica.Aritmetica;
import es.ipartek.aritmetica.Calculadora;

public class AppEjemploCalc {
    public static void main(String[] args) {

        double resultado = Calculadora.computar(10.0, 20.0, new Aritmetica() {
            @Override
            public double operacion(double a, double b) {
                return a + b;
            }
        });
        System.out.println(resultado);

        resultado = Calculadora.computar(10.0, 30, (a, b) -> a+b );

        System.out.println(resultado);
    }

    public static class AppEjemploFuncionales {
    }
}
