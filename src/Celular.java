import java.util.Locale;

public class Celular extends Producto {
    private String sistemaOperativo;
    private int ram;
    private int almacenamiento;

    public Celular(String codigo, String nombre, String marca, String modelo, double precio, int stock,
                   String sistemaOperativo, int ram, int almacenamiento) {
        super(codigo, nombre, marca, modelo, precio, stock);
        this.sistemaOperativo = sistemaOperativo;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public int getRam() {
        return ram;
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    @Override
    public String getCategoria() {
        return "Celular";
    }

    @Override
    public String aFormatoCSV() {
        return String.format(Locale.US, "CELULAR;%s;%s;%s;%s;%.2f;%d;%s;%d;%d",
                getCodigo(), getNombre(), getMarca(), getModelo(), getPrecio(), getStock(),
                sistemaOperativo, ram, almacenamiento);
    }

    @Override
    public String toString() {
        return super.toString() + " | SO: " + sistemaOperativo + ", RAM: " + ram + " GB, Almacenamiento: " + almacenamiento + " GB";
    }
}
