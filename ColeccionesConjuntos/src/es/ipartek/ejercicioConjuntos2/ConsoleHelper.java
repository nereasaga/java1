package es.ipartek.ejercicioConjuntos2;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ConsoleHelper {
    private static final Scanner scanner = new Scanner(System.in);

    // Expresiones regulares
    private static final Pattern REGEX_ENTERO = Pattern.compile("^-?\\d+$");
    private static final Pattern REGEX_DECIMAL = Pattern.compile("^-?\\d+(\\.\\d+)?$");
    private static final Pattern REGEX_BOOLEAN = Pattern.compile("^(?i)(SI|NO)$");


    public static int pedirEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            String entrada = scanner.nextLine().trim();
            if (REGEX_ENTERO.matcher(entrada).matches()) {
                return Integer.parseInt(entrada);
            }
            System.out.println("Entrada inválida. Debe ser un número entero.");
        }
    }

    public static int pedirEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje + ": ");
            String entrada = scanner.nextLine().trim();
            if (REGEX_ENTERO.matcher(entrada).matches()) {
                int valor = Integer.parseInt(entrada);
                if ( valor >= minimo && valor <= maximo ) {
                    return valor;
                }
                System.out.println("Valor fuera de rango");
            }
            System.out.println("Entrada inválida. Debe ser un número entero.");
        }
    }

    // Solicitar decimal (float)
    public static float pedirDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            String entrada = scanner.nextLine().trim();
            if (REGEX_DECIMAL.matcher(entrada).matches()) {
                return Float.parseFloat(entrada);
            }
            System.out.println("Entrada inválida. Debe ser un número decimal.");
        }
    }

    // Solicitar cadena
    public static String pedirCadena(String mensaje) {
        System.out.print(mensaje + ": ");
        return scanner.nextLine();
    }

    // Solicitar booleano
    public static boolean pedirBoolean(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (si/no): ");
            String entrada = scanner.nextLine().trim().toUpperCase();
            if (REGEX_BOOLEAN.matcher(entrada).matches()) {
                return entrada.equals("SI");
            }
            System.out.println("Entrada inválida. Debe ser true/false, si/no o 1/0.");
        }
    }
}
