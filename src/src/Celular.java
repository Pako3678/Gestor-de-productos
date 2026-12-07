public class Celular extends Producto {
    private String almacenamiento;
    private String ram;
    private String procesador;

    public Celular(String nombre, String modelo, String marca, String almacenamiento, String ram, String procesador) {
        this.nombre = nombre;
        this.modelo = modelo;
        this.marca = marca;
        this.almacenamiento = almacenamiento;
        this.ram = ram;
        this.procesador = procesador;
    }

    @Override
    public String toString() {
        return super.toString() + ", almacenamiento=" + almacenamiento + ", ram=" + ram + ", procesador=" + procesador;
    }
}
