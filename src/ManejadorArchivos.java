import java.io.*;
import java.util.ArrayList;

// Clase encargada de leer el archivo CSV inicial y exportar resultados nuevos
public class ManejadorArchivos {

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
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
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

                    Producto p = null;
                    // Instancia la clase exacta según la primera columna y la cantidad de datos
                    if (tipo.equalsIgnoreCase("COMPUTADORA") && d.length == 9) {
                        p = new Computadora(nombre, marca, modelo, d[5].trim(), Integer.parseInt(d[6].trim()), d[7].trim(), d[8].trim());
                    } else if (tipo.equalsIgnoreCase("CELULAR") && d.length == 8) {
                        p = new Celular(nombre, marca, modelo, d[5].trim(), Integer.parseInt(d[6].trim()), Integer.parseInt(d[7].trim()));
                    } else if (tipo.equalsIgnoreCase("PERIFERICO") && d.length == 7) {
                        p = new Periferico(nombre, marca, modelo, d[5].trim(), Boolean.parseBoolean(d[6].trim()));
                    } else if (tipo.equalsIgnoreCase("MONITOR") && d.length == 8) {
                        p = new Monitor(nombre, marca, modelo, d[5].trim(), Double.parseDouble(d[6].trim()), Integer.parseInt(d[7].trim()));
                    } else {
                        System.out.println("Aviso: Linea " + nroLinea + " ignorada por formato incorrecto.");
                    }

                    // Asigna el código único y agrega el producto a la lista
                    if (p != null) {
                        p.codigo = codigo;
                        lista.add(p);
                    }
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    // Atrapa errores si un número (RAM, Hz, pulgadas) tiene letras o faltan columnas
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
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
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