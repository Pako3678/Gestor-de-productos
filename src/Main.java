import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Producto> productos = new ArrayList<>();

        try (Scanner sc = new Scanner(System.in)) {
            boolean ejecutando = true;
            while (ejecutando) {
                System.out.println("\nGESTOR DE PRODUCTOS");
                System.out.println("1: Añadir producto");
                System.out.println("2: Eliminar producto");
                System.out.println("3: Salir");

                int opcion = leerEntero(sc, "Seleccione una opcion: ");
                switch (opcion) {
                    case 1:
                        agregarProducto(sc, productos);
                        break;
                    case 2:
                        eliminarProducto(sc, productos);
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }
            }
        }
    }

    private static void agregarProducto(Scanner sc, ArrayList<Producto> productos) {
        System.out.println("Tipo de producto:");
        System.out.println("1: Computadora");
        System.out.println("2: Celular");
        System.out.println("3: Periferico");
        System.out.println("4: Monitor");
        int tipo = leerEntero(sc, "Seleccione una opcion: ");
        if (tipo < 1 || tipo > 4) {
            System.out.println("Tipo de producto no valido.");
            return;
        }

        String codigo;
        do {
            codigo = leerTexto(sc, "Codigo: ");
            boolean codigoExiste = false;
            for (Producto existente : productos) {
                if (existente.codigo.equalsIgnoreCase(codigo)) {
                    codigoExiste = true;
                    break;
                }
            }
            if (codigoExiste) {
                System.out.println("Ya existe un producto con ese codigo.");
                codigo = null;
            }
        } while (codigo == null);

        String nombre = leerTexto(sc, "Nombre: ");
        String marca = leerTexto(sc, "Marca: ");
        String modelo = leerTexto(sc, "Modelo: ");
        Producto producto;

        switch (tipo) {
            case 1:
                String procesadorPc = leerTexto(sc, "Procesador: ");
                int ramPc = leerEntero(sc, "Memoria RAM (GB): ");
                String placaMadre = leerTexto(sc, "Placa madre: ");
                String placaVideo = leerTexto(sc, "Placa de video: ");
                producto = new Computadora(nombre, marca, modelo, procesadorPc, ramPc, placaMadre, placaVideo);
                break;
            case 2:
                String almacenamiento = leerTexto(sc, "Almacenamiento: ");
                String ramCelular = leerTexto(sc, "Memoria RAM: ");
                String procesadorCelular = leerTexto(sc, "Procesador: ");
                producto = new Celular(nombre, modelo, marca, almacenamiento, ramCelular, procesadorCelular);
                break;
            case 3:
                String tipoPeriferico = leerTexto(sc, "Tipo de periferico: ");
                String conexion = leerTexto(sc, "Tipo de conexion: ");
                producto = new Periferico(nombre, marca, modelo, tipoPeriferico, conexion);
                break;
            default:
                String resolucion = leerTexto(sc, "Resolucion: ");
                double pulgadas = leerDecimal(sc, "Tamano en pulgadas: ");
                int tasaRefresco = leerEntero(sc, "Tasa de refresco (Hz): ");
                producto = new Monitor(nombre, marca, modelo, resolucion, pulgadas, tasaRefresco);
                break;
        }

        producto.codigo = codigo;
        productos.add(producto);
        System.out.println("Producto añadido correctamente.");
    }

    private static void eliminarProducto(Scanner sc, ArrayList<Producto> productos) {
        String codigo = leerTexto(sc, "Codigo del producto a eliminar: ");
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).codigo.equalsIgnoreCase(codigo)) {
                productos.remove(i);
                System.out.println("Producto eliminado correctamente.");
                return;
            }
        }
        System.out.println("No se encontro un producto con ese codigo.");
    }

    private static String leerTexto(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static double leerDecimal(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }
}
