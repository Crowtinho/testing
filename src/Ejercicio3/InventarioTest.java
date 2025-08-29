package Ejercicio3;

import Ejercicio1.Producto;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class InventarioTest {

    private Inventario inventario;

    @Before
    public void inve(){
        inventario = new Inventario(new Producto("cloro"));
    }

    @Test
    public void aumentarStock(){
        inventario.agregarStock(25);
        assertEquals(25,inventario.getProducto().getCantidad());
    }

    @Test
    public void disminuirStock(){
        inventario.agregarStock(15);
        inventario.reducirStock(5);
        assertEquals(10,inventario.getProducto().getCantidad());
    }

    @Test
    public void lanzarError(){
        inventario.agregarStock(10);
        inventario.reducirStock(20);
        assertEquals(10, inventario.getProducto().getCantidad());
    }


}
