import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ManejadorArchivos manejador = new ManejadorArchivos();
        String rutaProductos = manejador.resolverRutaProductos();
        File carpetaBase = new File(rutaProductos).getParentFile();

        ArrayList<Producto> productos = manejador.leerProductos(rutaProductos);
        System.out.println("Archivo cargado: " + rutaProductos + " (" + productos.size() + " productos).");

        boolean huboCambios = false;

        try (Scanner sc = new Scanner(System.in)) {
            boolean ejecutando = true;
            while (ejecutando) {
                System.out.println("\n=== GESTOR DE PRODUCTOS TECNOLOGICOS ===");
                System.out.println("1: Listar todos los productos");
                System.out.println("2: Buscar por marca");
                System.out.println("3: Buscar por nombre, modelo o codigo");
                System.out.println("4: Filtrar por categoria");
                System.out.println("5: Filtrar por rango de precio");
                System.out.println("6: Filtrar por stock minimo");
                System.out.println("7: Agregar producto");
                System.out.println("8: Eliminar producto");
                System.out.println("9: Salir");

                int opcion = Validador.leerOpcionRango(sc, "Seleccione una opcion (1-9): ", 1, 9);
                switch (opcion) {
                    case 1:
                        listarProductos(productos);
                        break;
                    case 2:
                        buscarPorMarca(sc, productos, manejador, carpetaBase);
                        break;
                    case 3:
                        buscarPorTexto(sc, productos, manejador, carpetaBase);
                        break;
                    case 4:
                        filtrarPorCategoria(sc, productos, manejador, carpetaBase);
                        break;
                    case 5:
                        filtrarPorPrecio(sc, productos, manejador, carpetaBase);
                        break;
                    case 6:
                        filtrarPorStock(sc, productos, manejador, carpetaBase);
                        break;
                    case 7:
                        agregarProducto(sc, productos);
                        huboCambios = true;
                        break;
                    case 8:
                        if (eliminarProducto(sc, productos)) {
                            huboCambios = true;
                        }
                        break;
                    case 9:
                        if (huboCambios && !productos.isEmpty()) {
                            if (Validador.leerConfirmacion(sc, "Hubo cambios en el catalogo. Desea guardarlos en productos.csv? (S/N): ")) {
                                if (manejador.exportarResultados(productos, rutaProductos)) {
                                    System.out.println("Catalogo actualizado en " + rutaProductos);
                                }
                            }
                        }
                        ejecutando = false;
                        System.out.println("Saliendo del programa. Hasta luego!");
                        break;
                }
            }
        }
    }

    private static void listarProductos(ArrayList<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados para mostrar.");
            return;
        }
        System.out.println("\n--- LISTADO DE PRODUCTOS (" + productos.size() + ") ---");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i));
        }
    }

    private static void buscarPorMarca(Scanner sc, ArrayList<Producto> productos, ManejadorArchivos manejador, File carpetaBase) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados para buscar.");
            return;
        }
        String marcaBuscada = Validador.leerTextoNoVacio(sc, "Ingrese la marca a buscar: ").toLowerCase();
        ArrayList<Producto> resultados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getMarca().toLowerCase().contains(marcaBuscada)) {
                resultados.add(p);
            }
        }
        mostrarYExportarResultados(sc, manejador, resultados, "marca_" + marcaBuscada, carpetaBase);
    }

    private static void buscarPorTexto(Scanner sc, ArrayList<Producto> productos, ManejadorArchivos manejador, File carpetaBase) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados para buscar.");
            return;
        }
        String texto = Validador.leerTextoNoVacio(sc, "Ingrese nombre, modelo o codigo a buscar: ").toLowerCase();
        ArrayList<Producto> resultados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getNombre().toLowerCase().contains(texto)
                    || p.getModelo().toLowerCase().contains(texto)
                    || p.getCodigo().toLowerCase().contains(texto)) {
                resultados.add(p);
            }
        }
        mostrarYExportarResultados(sc, manejador, resultados, "busqueda_" + texto, carpetaBase);
    }

    private static void filtrarPorCategoria(Scanner sc, ArrayList<Producto> productos, ManejadorArchivos manejador, File carpetaBase) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados para filtrar.");
            return;
        }
        System.out.println("Seleccione la categoria:");
        System.out.println("1: Computadora");
        System.out.println("2: Celular");
        System.out.println("3: Periferico");
        System.out.println("4: Monitor");
        int cat = Validador.leerOpcionRango(sc, "Opcion (1-4): ", 1, 4);

        String categoriaElegida;
        switch (cat) {
            case 1:
                categoriaElegida = "Computadora";
                break;
            case 2:
                categoriaElegida = "Celular";
                break;
            case 3:
                categoriaElegida = "Periferico";
                break;
            default:
                categoriaElegida = "Monitor";
                break;
        }

        ArrayList<Producto> resultados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria().equalsIgnoreCase(categoriaElegida)) {
                resultados.add(p);
            }
        }
        mostrarYExportarResultados(sc, manejador, resultados, "categoria_" + categoriaElegida.toLowerCase(), carpetaBase);
    }

    private static void filtrarPorPrecio(Scanner sc, ArrayList<Producto> productos, ManejadorArchivos manejador, File carpetaBase) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados para filtrar.");
            return;
        }
        double precioMin = Validador.leerDecimalMinimo(sc, "Precio minimo: ", 0);
        double precioMax;
        while (true) {
            precioMax = Validador.leerDecimalMinimo(sc, "Precio maximo: ", 0);
            if (precioMax >= precioMin) {
                break;
            }
            System.out.println("Error: El precio maximo no puede ser menor que el minimo.");
        }

        ArrayList<Producto> resultados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= precioMin && p.getPrecio() <= precioMax) {
                resultados.add(p);
            }
        }
        String sufijo = "precio_" + (long) precioMin + "_a_" + (long) precioMax;
        mostrarYExportarResultados(sc, manejador, resultados, sufijo, carpetaBase);
    }

    private static void filtrarPorStock(Scanner sc, ArrayList<Producto> productos, ManejadorArchivos manejador, File carpetaBase) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados para filtrar.");
            return;
        }
        int stockMin = Validador.leerEnteroMinimo(sc, "Mostrar productos con stock mayor o igual a: ", 0);
        ArrayList<Producto> resultados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() >= stockMin) {
                resultados.add(p);
            }
        }
        mostrarYExportarResultados(sc, manejador, resultados, "stock_min_" + stockMin, carpetaBase);
    }

    private static void mostrarYExportarResultados(Scanner sc, ManejadorArchivos manejador,
                                                   ArrayList<Producto> resultados, String sufijoArchivo, File carpetaBase) {
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos que coincidan con el criterio.");
            return;
        }

        System.out.println("\n--- RESULTADOS ENCONTRADOS (" + resultados.size() + ") ---");
        for (int i = 0; i < resultados.size(); i++) {
            System.out.println((i + 1) + ". " + resultados.get(i));
        }

        if (Validador.leerConfirmacion(sc, "\nDesea guardar estos resultados en un archivo? (S/N): ")) {
            String limpio = sufijoArchivo.toLowerCase().replaceAll("[^a-z0-9_-]+", "_");
            String nombreArchivo = "resultados_" + limpio + ".csv";
            File destino = (carpetaBase != null) ? new File(carpetaBase, nombreArchivo) : new File(nombreArchivo);
            if (manejador.exportarResultados(resultados, destino.getPath())) {
                System.out.println("Resultados guardados correctamente en: " + destino.getPath());
            }
        }
    }

    private static void agregarProducto(Scanner sc, ArrayList<Producto> productos) {
        System.out.println("\nTipo de producto:");
        System.out.println("1: Computadora");
        System.out.println("2: Celular");
        System.out.println("3: Periferico");
        System.out.println("4: Monitor");
        int tipo = Validador.leerOpcionRango(sc, "Seleccione una opcion (1-4): ", 1, 4);

        String codigo;
        while (true) {
            codigo = Validador.leerTextoSinPuntoYComa(sc, "Codigo: ");
            boolean codigoExiste = false;
            for (Producto existente : productos) {
                if (existente.getCodigo().equalsIgnoreCase(codigo)) {
                    codigoExiste = true;
                    break;
                }
            }
            if (!codigoExiste) {
                break;
            }
            System.out.println("Error: Ya existe un producto con ese codigo.");
        }

        String nombre = Validador.leerTextoSinPuntoYComa(sc, "Nombre: ");
        String marca = Validador.leerTextoSinPuntoYComa(sc, "Marca: ");
        String modelo = Validador.leerTextoSinPuntoYComa(sc, "Modelo: ");
        double precio = Validador.leerDecimalMinimo(sc, "Precio: ", 0);
        int stock = Validador.leerEnteroMinimo(sc, "Stock: ", 0);

        Producto producto;
        switch (tipo) {
            case 1:
                String procesadorPc = Validador.leerTextoSinPuntoYComa(sc, "Procesador: ");
                int ramPc = Validador.leerEnteroMinimo(sc, "Memoria RAM (GB): ", 1);
                String placaMadre = Validador.leerTextoSinPuntoYComa(sc, "Placa madre: ");
                String placaVideo = Validador.leerTextoSinPuntoYComa(sc, "Placa de video: ");
                producto = new Computadora(codigo, nombre, marca, modelo, precio, stock,
                        procesadorPc, ramPc, placaMadre, placaVideo);
                break;
            case 2:
                String sistemaOperativo = Validador.leerTextoSinPuntoYComa(sc, "Sistema operativo: ");
                int ramCelular = Validador.leerEnteroMinimo(sc, "Memoria RAM (GB): ", 1);
                int almacenamiento = Validador.leerEnteroMinimo(sc, "Almacenamiento (GB): ", 1);
                producto = new Celular(codigo, nombre, marca, modelo, precio, stock,
                        sistemaOperativo, ramCelular, almacenamiento);
                break;
            case 3:
                String conexion = Validador.leerTextoSinPuntoYComa(sc, "Tipo de conexion (ej. USB, Bluetooth): ");
                boolean inalambrico = Validador.leerConfirmacion(sc, "Es inalambrico? (S/N): ");
                producto = new Periferico(codigo, nombre, marca, modelo, precio, stock, conexion, inalambrico);
                break;
            default:
                String resolucion = Validador.leerTextoSinPuntoYComa(sc, "Resolucion (ej. 1920x1080): ");
                double pulgadas = Validador.leerDecimalMinimo(sc, "Tamano en pulgadas: ", 1);
                int tasaRefresco = Validador.leerEnteroMinimo(sc, "Tasa de refresco (Hz): ", 1);
                producto = new Monitor(codigo, nombre, marca, modelo, precio, stock,
                        resolucion, pulgadas, tasaRefresco);
                break;
        }

        productos.add(producto);
        System.out.println("Producto agregado correctamente.");
    }

    private static boolean eliminarProducto(Scanner sc, ArrayList<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos para eliminar.");
            return false;
        }
        String codigo = Validador.leerTextoNoVacio(sc, "Codigo del producto a eliminar: ");
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                System.out.println("Producto encontrado: " + p);
                if (Validador.leerConfirmacion(sc, "Confirma eliminar este producto? (S/N): ")) {
                    productos.remove(i);
                    System.out.println("Producto eliminado correctamente.");
                    return true;
                }
                System.out.println("Eliminacion cancelada.");
                return false;
            }
        }
        System.out.println("No se encontro un producto con ese codigo.");
        return false;
    }
}
