package Tarea;

public class Producto {

    private String descripcion;
    private double costoVenta;

    public Producto() {
    }

    public Producto(double costoVenta, String descripcion) {
        this.costoVenta = costoVenta;
        this.descripcion = descripcion;
    }

    public double getCostoVenta() {
        return costoVenta;
    }

    public void setCostoVenta(double costoVenta) {
        this.costoVenta = costoVenta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return String.format("Producto-> %s, costo $%.1f", descripcion, costoVenta);
    }
}
