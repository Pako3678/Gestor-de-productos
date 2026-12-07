import java.util.Scanner;

// Clase utilitaria que valida todas las entradas por teclado y maneja excepciones
public class Validador {

    // Evita que el usuario ingrese textos vacíos o compuestos solo por espacios en blanco
    public static String leerTextoNoVacio(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Error: El campo no puede estar vacio.");
        }
    }

    // Controla NumberFormatException si el usuario escribe letras en lugar de un número entero
    public static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
            }
        }
    }

    // Controla NumberFormatException en números decimales (acepta tanto punto como coma)
    public static double leerDecimal(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero decimal valido.");
            }
        }
    }

    // Valida que una opción del menú esté dentro de un rango permitido (ej. del 1 al 5)
    public static int leerOpcionRango(Scanner sc, String mensaje, int min, int max) {
        while (true) {
            int opcion = leerEntero(sc, mensaje);
            if (opcion >= min && opcion <= max) {
                return opcion;
            }
            System.out.println("Error: Seleccione una opcion entre " + min + " y " + max + ".");
        }
    }

    // Valida respuestas binarias (S/N) evitando que ingresen cualquier otra letra
    public static boolean leerConfirmacion(Scanner sc, String mensaje) {
        while (true) {
            String resp = leerTextoNoVacio(sc, mensaje);
            if (resp.equalsIgnoreCase("S")) return true;
            if (resp.equalsIgnoreCase("N")) return false;
            System.out.println("Error: Ingrese 'S' para confirmar o 'N' para cancelar.");
        }
    }
}