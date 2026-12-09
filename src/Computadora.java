import java.util.Locale;

public class Computadora extends Producto {
    private String procesador;
    private int ram;
    private String placaMadre;
    private String placaVideo;

    public Computadora(String codigo, String nombre, String marca, String modelo, double precio, int stock,
                       String procesador, int ram, String placaMadre, String placaVideo) {
        super(codigo, nombre, marca, modelo, precio, stock);
        this.procesador = procesador;
        this.ram = ram;
        this.placaMadre = placaMadre;
        this.placaVideo = placaVideo;
    }

    public String getProcesador() {
        return procesador;
    }

    public int getRam() {
        return ram;
    }

    public String getPlacaMadre() {
        return placaMadre;
    }

    public String getPlacaVideo() {
        return placaVideo;
    }

    @Override
    public String getCategoria() {
        return "Computadora";
    }

    @Override
    public String aFormatoCSV() {
        return String.format(Locale.US, "COMPUTADORA;%s;%s;%s;%s;%.2f;%d;%s;%d;%s;%s",
                getCodigo(), getNombre(), getMarca(), getModelo(), getPrecio(), getStock(),
                procesador, ram, placaMadre, placaVideo);
    }

    @Override
    public String toString() {
        return super.toString() + " | Procesador: " + procesador + ", RAM: " + ram + " GB, Placa madre: " + placaMadre + ", Video: " + placaVideo;
    }
}
