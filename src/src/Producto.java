public class Producto {
    public String codigo;
    public String nombre;
    public String modelo;
    public String marca;

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [codigo=" + codigo + ", nombre=" + nombre + ", marca=" + marca + ", modelo=" + modelo + "]";
    }
}
