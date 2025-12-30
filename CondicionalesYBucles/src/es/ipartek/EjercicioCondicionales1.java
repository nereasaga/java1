package es.ipartek;

import java.util.Scanner;

public class EjercicioCondicionales1 {
    public static void main(String[] args) {
        // La app va a pedirnos un nombre de usuario y una clave
        // SI el nombre de usuario es "Ana" o "María" -> consideramos usuario reconocido
        // Si la contraseña es "Ipartek" -> consideramos contraseña OK
        // Si usuario no es reconocido -> Usuario desconocido
        // Si contraseña no es "Ipartek" -> Muestre "Contraseña incorrecta"
        // Si usuario reconocido y contraseña bien -> Muestre "Usuario OK"

        String usuario;
        String pass;

        Scanner scr = new Scanner(System.in);
        System.out.println("Introduce usuario");
        usuario = scr.nextLine();
        // System.out.println(usuario);
        if (usuario.equalsIgnoreCase("Maria")  || usuario.equalsIgnoreCase("Ana") ) {
            System.out.println("Introduce la contraseña");
            pass = scr.nextLine();
            if (pass.equalsIgnoreCase("Ipartek") ) {
                System.out.println("Usuario OK");
            } else {
                System.out.println("Contraseña incorrecta");
            }
        } else {
            System.out.println("Usuario desconocido");
        }

    }
}
