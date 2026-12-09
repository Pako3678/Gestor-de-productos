import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

// Clase encargada de leer el archivo CSV inicial y exportar resultados nuevos
public class ManejadorArchivos {

    // Resuelve la ubicación de productos.csv según desde qué carpeta se ejecute el programa
    public String resolverRutaProductos() {
        File local = new File("productos.csv");
        if (local.exists()) {
            return local.getPath();
        }
        File enSubcarpeta = new File("Gestor-de-productos-master", "productos.csv");
        if (enSubcarpeta.exists()) {
            return enSubcarpeta.getPath();
        }
        return "productos.csv";
    }

    // Lee productos.csv línea por línea y devuelve una lista con los objetos cargados
    public ArrayList<Producto> leerProductos(String rutaArchivo) {
        ArrayList<Producto> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        // Validación previa: evita que el programa falle si el archivo todavía no existe
        if (!archivo.exists()) {
            System.out.println("Error: No se encontro el archivo '" + rutaArchivo + "'.");
            return lista;
        }

        // try-with-resources: abre el archivo para lectura y lo cierra automáticamente al terminar
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            int nroLinea = 0;

            // Bucle while: recorre cada renglón del archivo hasta llegar al final (null)
            while ((linea = br.readLine()) != null) {
                nroLinea++;
                if (linea.trim().isEmpty()) continue; // Ignora renglones vacíos para evitar errores

                // Corta el renglón en pedazos usando el punto y coma como separador
                String[] d = linea.split(";");

                // try-catch interno: si una línea tiene un dato mal escrito, avisa y sigue leyendo las demás
                try {
                    String tipo = d[0].trim();
                    String codigo = d[1].trim();
                    String nombre = d[2].trim();
                    String marca = d[3].trim();
                    String modelo = d[4].trim();
                    double precio = Double.parseDouble(d[5].trim().replace(',', '.'));
                    int stock = Integer.parseInt(d[6].trim());

                    Producto p = null;
                    // Instancia la clase exacta según la primera columna y la cantidad de datos
                    if (tipo.equalsIgnoreCase("COMPUTADORA") && d.length == 11) {
                        p = new Computadora(codigo, nombre, marca, modelo, precio, stock,
                                d[7].trim(), Integer.parseInt(d[8].trim()), d[9].trim(), d[10].trim());
                    } else if (tipo.equalsIgnoreCase("CELULAR") && d.length == 10) {
                        p = new Celular(codigo, nombre, marca, modelo, precio, stock,
                                d[7].trim(), Integer.parseInt(d[8].trim()), Integer.parseInt(d[9].trim()));
                    } else if (tipo.equalsIgnoreCase("PERIFERICO") && d.length == 9) {
                        String flag = d[8].trim();
                        if (!flag.equalsIgnoreCase("true") && !flag.equalsIgnoreCase("false")) {
                            throw new IllegalArgumentException("Valor booleano invalido: " + flag);
                        }
                        p = new Periferico(codigo, nombre, marca, modelo, precio, stock,
                                d[7].trim(), Boolean.parseBoolean(flag));
                    } else if (tipo.equalsIgnoreCase("MONITOR") && d.length == 10) {
                        p = new Monitor(codigo, nombre, marca, modelo, precio, stock,
                                d[7].trim(), Double.parseDouble(d[8].trim().replace(',', '.')),
                                Integer.parseInt(d[9].trim()));
                    } else {
                        System.out.println("Aviso: Linea " + nroLinea + " ignorada por formato incorrecto.");
                    }

                    if (p != null) {
                        lista.add(p);
                    }
                } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                    // Atrapa errores si un número (precio, stock, RAM, Hz, pulgadas) es inválido o faltan columnas
                    System.out.println("Error de datos en linea " + nroLinea + " del CSV: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            // Atrapa errores graves de lectura en el disco
            System.out.println("Error de lectura en el archivo CSV: " + e.getMessage());
        }
        return lista;
    }

    // Guarda en un nuevo archivo CSV los resultados obtenidos en una búsqueda
    public boolean exportarResultados(ArrayList<Producto> resultados, String nombreArchivo) {
        // Validación: no crea archivos vacíos si no hubo resultados
        if (resultados == null || resultados.isEmpty()) {
            System.out.println("Error: No hay datos para exportar.");
            return false;
        }

        // BufferedWriter escribe los datos en disco de forma eficiente
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(nombreArchivo), StandardCharsets.UTF_8))) {
            for (Producto p : resultados) {
                bw.write(p.aFormatoCSV()); // Convierte cada objeto a su línea separada por ';'
                bw.newLine(); // Agrega salto de línea
            }
            return true;
        } catch (IOException e) {
            // Atrapa errores si el archivo está bloqueado o no hay permisos para guardar
            System.out.println("Error al escribir el archivo '" + nombreArchivo + "': " + e.getMessage());
            return false;
        }
    }
}
