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

                System.out.print("Seleccione una opcion: ");
                int opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        agregarProducto(sc, productos);
                        break;
                    case 2:
                        eliminarProducto(sc, productos);
                        break;
                    case 3:
                        ejecutando = false;
                        break;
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
        System.out.print("Seleccione una opcion: ");
        int tipo = Integer.parseInt(sc.nextLine());

        String codigo = leerTexto(sc, "Codigo: ");

        String nombre = leerTexto(sc, "Nombre: ");
        String marca = leerTexto(sc, "Marca: ");
        String modelo = leerTexto(sc, "Modelo: ");
        Producto producto;

        switch (tipo) {
            case 1:
                String procesadorPc = leerTexto(sc, "Procesador: ");
                System.out.print("Memoria RAM (GB): ");
                int ramPc = Integer.parseInt(sc.nextLine());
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
                System.out.print("Tamano en pulgadas: ");
                double pulgadas = Double.parseDouble(sc.nextLine().replace(',', '.'));
                System.out.print("Tasa de refresco (Hz): ");
                int tasaRefresco = Integer.parseInt(sc.nextLine());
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

}
