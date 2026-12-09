import java.util.Locale;

public class Periferico extends Producto {
    private String conexion;
    private boolean inalambrico;

    public Periferico(String codigo, String nombre, String marca, String modelo, double precio, int stock,
                      String conexion, boolean inalambrico) {
        super(codigo, nombre, marca, modelo, precio, stock);
        this.conexion = conexion;
        this.inalambrico = inalambrico;
    }

    public String getConexion() {
        return conexion;
    }

    public boolean isInalambrico() {
        return inalambrico;
    }

    @Override
    public String getCategoria() {
        return "Periferico";
    }

    @Override
    public String aFormatoCSV() {
        return String.format(Locale.US, "PERIFERICO;%s;%s;%s;%s;%.2f;%d;%s;%b",
                getCodigo(), getNombre(), getMarca(), getModelo(), getPrecio(), getStock(),
                conexion, inalambrico);
    }

    @Override
    public String toString() {
        return super.toString() + " | Conexion: " + conexion + ", Inalambrico: " + (inalambrico ? "Si" : "No");
    }
}
