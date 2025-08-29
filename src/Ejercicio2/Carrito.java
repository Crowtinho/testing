package Ejercicio2;

import Ejercicio1.Producto;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private List<Producto> lista;

    public Carrito() {
        lista = new ArrayList<>();
    }

    public void agregarProducto(Producto producto){
        lista.add(producto);
    }

    public boolean estaVacio(){
        return  lista.isEmpty();
    }

    public int getCantidadProductos(){
        return  lista.size();
    }
}
