
package es.ipartek.ejercicioListas1;

import java.util.Scanner;
/**
 * 
 * @author Alain
 *
 */
public class Teclado3 {
	
	/**
	 * comentar
	 */
	private static Scanner sc= new Scanner(System.in);

	
	public static String pedirTexto(String mensaje) {

		System.out.println(mensaje);
		String texto = sc.nextLine();
		return texto;
	}

	public static boolean pedirBoolean(String mensaje) {
		boolean resultado = false;
		boolean salir = false;

		while (salir == false) {
			System.out.println(mensaje);
			System.out.println("Introduzca <S> o <N>");
			String texto = sc.nextLine();
			if (texto.equalsIgnoreCase("S")) {
				resultado = true;
				salir = true;
			} else if (texto.equalsIgnoreCase("N")) {
				resultado = false;
				salir = true;
			} else {
				System.out.println("OPCION no valida.");

			}
		} // fin del while

		return resultado;

	}

	public static double pedirNumeroDoubleRango(String mensaje, double min, double max) {
		boolean salir = false;
		double numero = 0.0;

		double minVerdadero = Math.min(min, max);
		double maxVerdadero = Math.max(min, max);

		while (salir == false) {
			try {
				System.out.println(mensaje);
				System.out.println("El separador decimal es el punto (.)");
				System.out.println("el numero debe estar entre " + minVerdadero + " y " + maxVerdadero + "");
				String texto = sc.nextLine();

				texto = texto.replace(",", ".");
				numero = Double.parseDouble(texto);

				if (numero >= minVerdadero && numero <= maxVerdadero) {
					System.out.println(numero);
					salir = true;
				} else {
					throw new NumberFormatException();
				}
			} catch (NumberFormatException e) {
				System.out.println("El valor numerico esta mal. mete un numero double negativo");
			}
		}
		return numero;
	}

	public static double pedirNumeroDoubleNegativo(String mensaje) {
		boolean salir = false;
		double numero = 0.0;

		while (salir == false) {
			try {
				System.out.println(mensaje);
				System.out.println("El separador decimal es el punto (.)");
				String texto = sc.nextLine();

				texto = texto.replace(",", ".");
				numero = Double.parseDouble(texto);

				if (numero >= 0.0) {
					throw new NumberFormatException();
				} else {
					System.out.println(numero);
					salir = true;
				}
			} catch (NumberFormatException e) {
				System.out.println("El valor numerico esta mal. mete un numero double negativo");
			}
		}
		return numero;
	}

	public static double pedirNumeroDoublePositivo(String mensaje) {
		boolean salir = false;
		double numero = 0.0;

		while (salir == false) {
			try {

				System.out.println(mensaje);
				System.out.println("El separador decimal es el punto (.)");
				String texto = sc.nextLine();

				texto = texto.replace(",", ".");
				numero = Double.parseDouble(texto);

				if (numero < 0.0) {
					throw new NumberFormatException();
				} else {
					System.out.println(numero);
					salir = true;
				}
			} catch (NumberFormatException e) {
				System.out.println("El valor numerico esta mal. mete un numero double positivo");
			}
		}

		return numero;

	}

	public static double pedirNumeroDouble(String mensaje) {
		boolean salir = false;
		double numero = 0.0;

		while (salir == false) {
			try {

				System.out.println(mensaje);
				System.out.println("El separador decimal es el punto (.)");
				String texto = sc.nextLine();

				texto = texto.replace(",", ".");

				numero = Double.parseDouble(texto);

				System.out.println(numero);
				salir = true;
			} catch (NumberFormatException e) {
				System.out.println("El valor numerico esta mal. mete un numero double");
			}
			// lo que ponga aqui, lo hace si hay fallo y si no hay fallo tambien
		}

		return numero;
	}

	public static int pedirNumeroRango(String mensaje, int min, int max) {
		boolean salir = false;
		int minVerdadero = Math.min(min, max);
		int maxVerdadero = Math.max(min, max);
		int numero = 0;

		while (salir == false) {
			try {

				System.out.println(mensaje);
				System.out.println("el numero debe estar entre " + minVerdadero + " y " + maxVerdadero + "");
				String texto = sc.nextLine();
				numero = Integer.parseInt(texto);

				if (numero >= minVerdadero && numero <= maxVerdadero) {
					salir = true;
				} else {
					throw new NumberFormatException();
				}
			} catch (NumberFormatException e) {
				System.out.println("el numero no esta en rango");
			}
		}
		return numero;
	}

	public static int pedirNumeroNegativo(String mensaje) {
		boolean salir = false;
		int numero = 0;

		while (salir == false) {
			// pedirNumeroEnteroPositivos
			try {

				System.out.println(mensaje);
				String texto = sc.nextLine();
				numero = Integer.parseInt(texto);// si falla, salta a la excepcion
				if (numero > 0) {
					throw new NumberFormatException();
				} else {
					System.out.println(numero);
					salir = true;
				}
			} catch (NumberFormatException e) {
				System.out.println("meta un numero positivo");
			}
		}
		return numero;
	}

	public static int pedirNumeroPositivo(String mensaje) {
		boolean salir = false;
		int numero = 0;

		while (salir == false) {
			// pedirNumeroEnteroPositivos
			try {

				System.out.println(mensaje);
				String texto = sc.nextLine();
				numero = Integer.parseInt(texto);// si falla, salta a la excepcion
				if (numero < 0) {
					throw new NumberFormatException();
				} else {
					salir = true;
				}
			} catch (NumberFormatException e) {
				System.out.println("meta un numero positivo");
			}
		}
		return numero;
	}

	public static int pedirNumero(String mensaje) {
		boolean salir = false;
		int numero = 0;

		while (salir == false) {
			try {

				System.out.println(mensaje);
				String texto = sc.nextLine();
				numero = Integer.parseInt(texto);
				salir = true;
			} catch (NumberFormatException e) {
				System.out.println("El valor numerico esta mal. mete un numero");
			}
			// lo que ponga aqui, lo hace si hay fallo y si no hay fallo tambien
		}

		return numero;
	}

}
