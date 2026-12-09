import java.util.Locale;

public abstract class Producto {
    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, String marca, String modelo, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.stock = stock;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public abstract String getCategoria();

    public abstract String aFormatoCSV();

    @Override
    public String toString() {
        return String.format(Locale.US, "[%s] %s | %s (%s %s) | Precio: $%.2f | Stock: %d",
                codigo, getCategoria(), nombre, marca, modelo, precio, stock);
    }
}
