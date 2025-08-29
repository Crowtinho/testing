package Ejercicio3;

import Ejercicio1.Producto;

public class Inventario {

    private Producto producto;

    public Inventario() {
    }

    public Inventario(Producto producto) {
        this.producto = producto;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public void agregarStock(int cantidad){
        if (cantidad<=0){
            throw new IllegalArgumentException("no puede ingresar una cantidad menor a 0");
        }else{
            int canti = producto.getCantidad();
            producto.setCantidad(canti + cantidad);
        }
    }

    public void reducirStock(int cantidad){
        if (cantidad<= producto.getCantidad()){
            producto.setCantidad(producto.getCantidad() - cantidad);
        }else{
            throw new IllegalArgumentException("cantidad mayor a disponible");
        }
    }

    public void getStock(){
        System.out.println(producto);
    }



}
