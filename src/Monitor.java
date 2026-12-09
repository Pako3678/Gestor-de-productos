import java.util.Locale;

public class Monitor extends Producto {
    private String resolucion;
    private double pulgadas;
    private int tasaRefresco;

    public Monitor(String codigo, String nombre, String marca, String modelo, double precio, int stock,
                   String resolucion, double pulgadas, int tasaRefresco) {
        super(codigo, nombre, marca, modelo, precio, stock);
        this.resolucion = resolucion;
        this.pulgadas = pulgadas;
        this.tasaRefresco = tasaRefresco;
    }

    public String getResolucion() {
        return resolucion;
    }

    public double getPulgadas() {
        return pulgadas;
    }

    public int getTasaRefresco() {
        return tasaRefresco;
    }

    @Override
    public String getCategoria() {
        return "Monitor";
    }

    @Override
    public String aFormatoCSV() {
        return String.format(Locale.US, "MONITOR;%s;%s;%s;%s;%.2f;%d;%s;%.1f;%d",
                getCodigo(), getNombre(), getMarca(), getModelo(), getPrecio(), getStock(),
                resolucion, pulgadas, tasaRefresco);
    }

    @Override
    public String toString() {
        return super.toString() + " | Resolucion: " + resolucion + ", Pulgadas: " + pulgadas + "\", Refresco: " + tasaRefresco + " Hz";
    }
}
