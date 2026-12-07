public class Computadora extends Producto{
    private String procesador;
    private int ram;
    private String placaMadre;
    private String placaVideo;

    public Computadora(String nombre, String marca, String modelo, String procesador, int ram, String placaMadre, String placaVideo) {
        this.procesador = procesador;
        this.ram = ram;
        this.placaMadre = placaMadre;
        this.placaVideo = placaVideo;
        this.nombre = nombre;
        this.modelo = modelo;
        this.marca = marca;
    }

    @Override
    public String toString() {
        return super.toString() + ", procesador=" + procesador + ", ram=" + ram + " GB, placa madre=" + placaMadre + ", placa de video=" + placaVideo;
    }
}
