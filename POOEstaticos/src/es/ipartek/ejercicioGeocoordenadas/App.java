package es.ipartek.ejercicioGeocoordenadas;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        System.out.println("Distancia desde Bilbao hasta Madrid:");
        System.out.println(GeoCoordenada.calcularDistancia(GeoCoordenada.fromBilbao(), GeoCoordenada.fromMadrid()));
        System.out.println("Distancia desde Barcelona hasta Sevilla;");
        System.out.println(GeoCoordenada.calcularDistancia(GeoCoordenada.fromBarcelona(), GeoCoordenada.fromSevilla()));

        Scanner scr = new Scanner(System.in);
        int grados;
        int minutos;
        int segundos;
        double latitud = 0;
        double longitud = 0;

        System.out.println("Introduce los grados de la latitud:");
        grados = Integer.parseInt(scr.nextLine());
        System.out.println("Introduce los minutos de la latitud:");
        minutos = Integer.parseInt(scr.nextLine());
        System.out.println("Introduce los segundos de la latitud:");
        segundos = Integer.parseInt(scr.nextLine());
        try{
            latitud = GeoCoordenada.fromGms(grados, minutos, segundos);
        } catch (SegundoInvalidoException e) {
            System.out.println(e.getMessage());
        } catch (MinutoInvalidoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Introduce los grados de la longitud:");
        grados = Integer.parseInt(scr.nextLine());
        System.out.println("Introduce los minutos de la longitud:");
        minutos = Integer.parseInt(scr.nextLine());
        System.out.println("Introduce los segundos de la longitud:");
        segundos = Integer.parseInt(scr.nextLine());
        try{
            longitud = GeoCoordenada.fromGms(grados, minutos, segundos);
        } catch (SegundoInvalidoException e) {
            System.out.println(e.getMessage());
        } catch (MinutoInvalidoException e) {
            System.out.println(e.getMessage());
        }

        GeoCoordenada geoC = new GeoCoordenada(latitud, longitud);

        System.out.println(geoC.toString());

    }
}
