public class Periferico extends Producto {
    private String tipo;
    private String conexion;

    public Periferico(String nombre, String marca, String modelo, String tipo, String conexion) {
        this.nombre = nombre;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.conexion = conexion;
    }

    @Override
    public String toString() {
        return super.toString() + ", tipo=" + tipo + ", conexion=" + conexion;
    }
}
