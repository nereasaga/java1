package es.ipartek.EjercicioGenericos1;

import es.ipartek.EjercicioGenericos1.modelo.IMedible;
import es.ipartek.EjercicioGenericos1.modelo.Masa;
import es.ipartek.EjercicioGenericos1.modelo.Temperatura;
import es.ipartek.EjercicioGenericos1.modelo.Velocidad;
import es.ipartek.EjercicioGenericos1.repo.Medidor;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        Velocidad[] velocidades = new Velocidad[] {
                new Velocidad(10), new Velocidad(20), new Velocidad(30)
        };

        System.out.println((Medidor.mayor(velocidades).getValor()));

        Masa[] masas = new Masa[] {new Masa(10), new Masa(20), new Masa(30)};
        System.out.println((Medidor.menor(masas)).getValor());

        Temperatura[] temps = new Temperatura[] {new Temperatura(10), new Temperatura(20),
                        new Temperatura(30)};
        System.out.println(Medidor.media(temps));


    }
}
