package es.ipartek;

public class Switch {

    public static void main(String[] args) {

        // Cnstantes --> es un identificador cuyo valor una vez declarado no puede cambiar
        final int DOMINGO = 1;
        final int LUNES = 2;

        int dia = 1;

        // La variable de control tiene que ser de tipo integral
        // enteros
        // cadenas
        // enumerados

        // No funciona con Rangos

        // No permite decimales
        switch (dia) {
            case DOMINGO: {
                System.out.println("Domingo");
            }; break;
            case LUNES: {
                System.out.println("Lunes");
            }; break;
            case 3: {
                System.out.println("Martes");
            }; break;
            case 4: {
                System.out.println("Miércoles");
            }; break;
            case 5: {
                System.out.println("Jueves");
            }; break;
            case 6: {
                System.out.println("Viernes");
            }; break;
            case 7: {
                System.out.println("Sábado");
            }; break;
            default: {
                System.out.println("Día desconocido");
            }

        }

    }
}
