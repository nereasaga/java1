package es.ipartek.EjercicioExcepciones1;

import java.util.Scanner;

public class App {
    public static Tiempo solicitarTiempo() {
        Scanner scr = new Scanner(System.in);
        int hora;
        int minutos;
        int segundos;
        Tiempo tiempo = null;

        do {
            try {
                System.out.println("Introduce una hora de inicio");
                hora = Integer.parseInt(scr.nextLine());
                System.out.println("Introduce minutos");
                minutos = Integer.parseInt(scr.nextLine());
                System.out.println("Introduce segundos");
                segundos = Integer.parseInt(scr.nextLine());
                tiempo = new Tiempo(hora, minutos, segundos);
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());;
            } catch (HoraInvalidaException e) {
                System.out.println(e.getMessage());
            } catch (MinutosInvalidoException e) {
                System.out.println(e.getMessage());
            } catch (SegundosInvalidoException e) {
                System.out.println(e.getMessage());
            }
        } while (tiempo == null);
        return tiempo;
    }

    public static void main(String[] args) {
         Tiempo inicio = null;
         Tiempo fin = null;

         inicio = solicitarTiempo();
         do {
             System.out.println("Tiempo de fin: ");
             fin = solicitarTiempo();
             if (inicio.equals(fin)) {
                 System.out.println("El tiempo de inicio y el final no deben ser iguales.");
             }
         } while (inicio.equals(fin));

         int tDif = fin.getSegundosTotales() - inicio.getSegundosTotales();
         try {
             Tiempo t = new Tiempo(tDif);
             System.out.println("Tiempo dife: "+ t);
         } catch (Exception e) {
             System.out.println(e.getMessage());
             System.out.println("El tiempo final no puede ser anterior al inicio");
         }


        }


    }

