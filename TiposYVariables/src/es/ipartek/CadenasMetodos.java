package es.ipartek;

import java.util.Arrays;

public class CadenasMetodos {
    public static void main(String[] args) {

        String nombre = "    ";

        // Comprobar si la cadena está vacía == ""
        System.out.println("Esta vacía: " + nombre.isEmpty());
        //Comprobar si la cadena solo tiene espacios en blanco
        System.out.println("Solo tiene blancos: " + nombre.isBlank());

        // Eliminar espacios en blanco al principio y al final
        nombre = " Nerea ";
        System.out.println("[" + nombre + "]");
        String nombreSinEspacios = nombre.trim();
        System.out.println("Trim: [" + nombreSinEspacios + "]");

        // Obtener longitud de cadena
        nombre = nombre.trim();
        int longitud = nombre.length();
        System.out.println("Longitud de " + nombre + " es " + longitud);

        // Conversión Mayus / Minus
        // a mayus
        String nombreMayus = nombre.toUpperCase();
        System.out.println("En mayúsculas: " + nombreMayus);
        // a minus
        String nombreMinus = nombreMayus.toLowerCase();
        System.out.println("En minúsculas: " + nombreMinus);

        // case sensitive
        System.out.println("Comparación con equals: " + nombreMinus.equals(nombreMayus));
        // not case sensitive
        System.out.println("Comparación con equalsIgnoreCase: " + nombreMinus.equalsIgnoreCase(nombreMayus));

        // Compara strings y devuelve el orden como int
        String nombre1 = "Vlad";
        String nombre2 = "Nerea";
        int orden = nombre1.compareTo(nombre2);
        // SI el valor de orden es mayor que 0 significa que nombre1 está más próximo a la Z que nombre2
        System.out.println(orden);
        orden = nombre2.compareTo(nombre1);
        // Si el numero que devuelve es <0 nombre2 está más próximo a A que nombre1
        System.out.println(orden);

        // Obtener primer caracter
        nombre = "Nerea";
        char primeraLetra = nombre.charAt(0);
        System.out.println("Primera letra: " + primeraLetra);
        // Obtener último caracter
        longitud = nombre.length();
        char ultimaLetra = nombre.charAt(longitud-1);
        System.out.println("Última letra: "+ ultimaLetra);

        // Obtener subcadenas
        String numCuenta = "000-12345-999";
        // Retorna todos caracteres desde posición indicada (incluida) hasta el final
        String parte = numCuenta.substring(3);
        System.out.println("Substring(3): " + parte);
        // Retorna caracertes desde posicion X hasta posición Y-1
        String parte1 = numCuenta.substring(4, 9);
        System.out.println("Substring(4, 9): " + parte1);

        // Métodos de comprobación
        // Comprobar prefijo
        nombre = "Nerea";
        boolean empiezaPorNe = nombre.startsWith("Ne");
        System.out.println(nombre + " empieza por Ne? " + empiezaPorNe);
        // Comprobar sufijo
        String dominio = "nerea.com";
        String sufijo = ".com";
        boolean terminaOK = dominio.endsWith(sufijo);
        System.out.println(dominio + " termina con " + sufijo + terminaOK);
        // Contiene X
        String mail = "none@none.com";
        boolean arrobaOK = mail.contains("@");
        System.out.println(mail + " tiene @? " + arrobaOK);

        // Reemplazo
        String cifraEn = "123.45";
        String cifraEs = cifraEn.replace('.', ',');
        System.out.println("Cifra en EN: " + cifraEn);
        System.out.println("Cifra en ES: " + cifraEs);

        String frase = "El sol del verano";
        String modificada = frase.replace("El sol", "La luna");
        System.out.println("Frase: " + frase);
        System.out.println("Frase modificada: " + modificada);

        // Método de búsqueda
        // indexOf posicion de la primera aparición del caracer indicado o -1 si no está presente
        String numero = "123.456";
        int posicion = numero.indexOf('.');
        System.out.println(numero + " tiene el punto en índice " + posicion);

        frase = "El sol del verano en verano";
        posicion = frase.indexOf("verano");
        System.out.println(frase + " tiene la palabra verano a partir de la posición: " + posicion);

        //lastIndexOf()  posición de la última aparición
        posicion = frase.lastIndexOf("verano");
        System.out.println(frase + " tiene la ultima aparicion de verano esta en el indice " + posicion);

        String tiempo = "10,20,30,40";
        int posPrimeraComa = tiempo.indexOf(',');
        int posIntermediaComa = tiempo.indexOf(',', posPrimeraComa+1);
        int posUltimaComa = tiempo.lastIndexOf(',');

        System.out.printf("1º %d 2º %d 3º %d \n", posPrimeraComa, posIntermediaComa, posUltimaComa);

        String valor2 = tiempo.substring(posPrimeraComa+1, posIntermediaComa);

        // Split, fragmentación recibe exp Reg y retorna un array de cadenas
        tiempo = "10.20.30.40";
        String[] valores = tiempo.split("\\.");
        String primerValor = valores[0];
        String segundoValor = valores[1];
        int valoresObtenidos = valores.length;
        System.out.printf("1er valor %s 2do valor %s de %d valores\n", primerValor, segundoValor, valoresObtenidos);
        String valoresCadena = Arrays.toString(valores);
        System.out.printf("Fragmentado: %s\n", valoresCadena);

    }
}
