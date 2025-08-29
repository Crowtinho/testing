package Ejercicio2;

import Ejercicio1.Producto;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CarritoTest {

    private Carrito carrito;

    @Test
    public void carritoVacio(){
        carrito = new Carrito();
        boolean valor = carrito.estaVacio();
//        assertTrue(carrito.estaVacio());
        assertEquals(true,valor);
    }

    @Test
    public void addCarrito(){
        carrito = new Carrito();
        carrito.agregarProducto(new Producto("cloro",100));
        assertTrue(!carrito.estaVacio());
    }

    @Test
    public void conteoProductos(){
        carrito = new Carrito();
        carrito.agregarProducto(new Producto("cloro"));
        carrito.agregarProducto(new Producto("fanta",50));
        carrito.agregarProducto(new Producto("pepsi",10,10));

        assertEquals(3,carrito.getCantidadProductos());

    }





}
