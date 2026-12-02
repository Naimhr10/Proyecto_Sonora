package Sonora;

import java.util.Scanner;

/**
 * Utilidades para leer datos del teclado con validacion.
 */
public class Entrada {
    private static final Scanner scanner = new Scanner(System.in);

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido");
            }
        }
    }

    /** Lee un texto que no puede quedar vacio. */
    public static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("No puede estar vacio");
        }
    }

    /** Lee una linea tal cual (puede estar vacia). */
    public static String leerLinea(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
}
