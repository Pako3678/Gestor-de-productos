public class Monitor extends Producto {
    private String resolucion;
    private double pulgadas;
    private int tasaRefresco;

    public Monitor(String nombre, String marca, String modelo, String resolucion, double pulgadas, int tasaRefresco) {
        this.nombre = nombre;
        this.marca = marca;
        this.modelo = modelo;
        this.resolucion = resolucion;
        this.pulgadas = pulgadas;
        this.tasaRefresco = tasaRefresco;
    }

    @Override
    public String toString() {
        return super.toString() + ", resolucion=" + resolucion + ", pulgadas=" + pulgadas + ", tasa de refresco=" + tasaRefresco + " Hz";
    }
}
