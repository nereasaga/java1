package es.ipartek.ejercicioTransporte;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);

        Transporte[] flota = new Transporte[]{
                new Autobus(70, 120.0f, 5.0f, 10 ),
                new Tren(150, 250.0f, 12.0f),
                new Avion(180, 700.0f, 1500.0f, 200.0f)
        };

        System.out.println("Indica la distancia en kilometros del recorrido");
        float distancia = Float.parseFloat(scr.nextLine());
        System.out.println("Indica el número de pasajeros");
        int pasajeros = Integer.parseInt(scr.nextLine());

        for( Transporte t: flota) {
            t.mostrarInfo();
            System.out.printf("Tiempo %.2fh\n", t.calcularTiempo( distancia ));
            System.out.printf("Coste %,.2f€\n", t.calcularCoste( distancia ));
            System.out.println( ( t.getCapacidad() >= pasajeros) ? "Tiene capacidad" : "No tiene capacidad");
            if ( t instanceof IEcoEvaluable eco ) {
                System.out.printf("CO2 producido %.2fg\n", eco.calcularEmisionesCO2(distancia));
            } else {
                System.out.println("Vehiculo no ecolodigo");
            }
            System.out.println();
        }


    }

}
