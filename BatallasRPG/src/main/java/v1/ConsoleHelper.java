package v1;

import java.util.Scanner;

public class ConsoleHelper {

    public static int pedirEntero( String mensaje ) {
        int valor = 0;
        boolean ok = false;
        do {
            try {
                Scanner scr = new Scanner(System.in);
                System.out.println(mensaje);
                valor = Integer.parseInt(scr.nextLine());
                ok = true;
            } catch (NumberFormatException ex) {
                System.out.println("Error. Valor no valido");
            }
        } while(!ok);
        return valor;
    }

    public static long pedirLong( String mensaje ) {
        long valor = 0;
        boolean ok = false;
        do {
            try {
                Scanner scr = new Scanner(System.in);
                System.out.println(mensaje);
                valor = Long.parseLong(scr.nextLine());
                ok = true;
            } catch (NumberFormatException ex) {
                System.out.println("Error. Valor no valido");
            }
        } while(!ok);
        return valor;
    }

    public static double pedirDecimal( String mensaje ) {
        double valor = 0.0;
        boolean ok = false;
        do {
            try {
                Scanner scr = new Scanner(System.in);
                System.out.println(mensaje);
                valor = Double.parseDouble(scr.nextLine());
                ok = true;
            } catch (NumberFormatException ex) {
                System.out.println("Error. Valor no valido");
            }
        } while(!ok);
        return valor;
    }

    public static double pedirDecimal( String mensaje, double valorMinimo, double valorMaximo) {
        double valor;
        boolean ok;
        do {
            valor = pedirDecimal(mensaje);
            ok = ( valor >= valorMinimo && valor <= valorMaximo );
            if ( !ok ) {
                System.out.println("Error. El valor no está en el rango requerido");
            }
        } while ( !ok);
        return valor;
    }

    public static int pedirEntero( String mensaje, int valorMinimo, int valorMaximo ) {
        int valor;
        boolean ok;
        do {
            valor = pedirEntero(mensaje);
            ok = ( valor >= valorMinimo && valor <= valorMaximo );
            if ( !ok ) {
                System.out.println("Error. El valor no está en el rango requerido");
            }
        } while ( !ok);
        return valor;
    }

    public static String pedirCadena( String mensaje ) {
        Scanner scr = new Scanner(System.in);
        String cadena;
        do {
            System.out.println(mensaje);
            cadena = scr.nextLine();
            if ( !cadena.isBlank() ) {
                return cadena;
            } else {
                System.out.println("La cadena no puede ser vacía");
            }
        } while( true);
    }

    public static boolean pedirConfirmacion( String mensaje ) {
        String respuesta;
        do {
           respuesta = pedirCadena(mensaje + " (s/n)?");
           if ( respuesta.trim().equalsIgnoreCase("S")) return true;
           if ( respuesta.trim().equalsIgnoreCase("N")) return false;
        } while ( true );
    }

    public static float pedirFloat( String mensaje ) {
        float valor = 0.0f;
        boolean ok = false;
        do {
            try {
                Scanner scr = new Scanner(System.in);
                System.out.println(mensaje);
                valor = Float.parseFloat(scr.nextLine());
                ok = true;
            } catch (NumberFormatException ex) {
                System.out.println("Error. Valor no valido");
            }
        } while(!ok);
        return valor;
    }

    public static float pedirFloat( String mensaje, float valorMinimo) {
        float valor;
        boolean ok;
        do {
            valor = pedirFloat(mensaje);
            ok = ( valor >= valorMinimo);
            if ( !ok ) {
                System.out.println("Error. El valor no está en el rango requerido");
            }
        } while ( !ok);
        return valor;
    }

    public static float pedirFloat( String mensaje, float valorMinimo, float valorMax) {
        float valor;
        boolean ok;
        do {
            valor = pedirFloat(mensaje);
            ok = ( valor >= valorMinimo && valor <= valorMax);
            if ( !ok ) {
                System.out.println("Error. El valor no está en el rango requerido");
            }
        } while ( !ok);
        return valor;
    }
}
