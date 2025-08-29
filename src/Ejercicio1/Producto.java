package Ejercicio1;

public class Producto {
    private String nombre;
    private double precioBase;
    private double descuento;
    private int cantidad;

    public Producto() {
    }

    public Producto(String nombre) {
        this.nombre = nombre;
    }

    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public Producto(String nombre, double precioBase, double descuento) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.descuento = descuento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(float precioBase) {
        this.precioBase = precioBase;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(float descuento) {
        this.descuento = descuento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", precioBase=" + precioBase +
                ", descuento=" + descuento +
                ", cantidad=" + cantidad +
                '}';
    }

    public double calcularPrecioFinal(double discount){
        return precioBase - (precioBase*discount);
    }
}
