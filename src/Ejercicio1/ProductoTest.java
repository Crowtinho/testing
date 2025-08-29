package Ejercicio1;


import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ProductoTest {

    private Producto producto;

    @Before
    public void pro(){
        producto = new Producto("cloro",100);
    }

    @Test
    public void discount0(){
        double resultado = producto.calcularPrecioFinal(0);
        assertEquals(100,resultado,0.0001);
    }
    @Test
    public void discount10(){
        double resultado = producto.calcularPrecioFinal(0.1);
        assertEquals(90,resultado,0.0001);
    }
    @Test
    public void discount50(){
        double resultado = producto.calcularPrecioFinal(0.5);
        assertEquals(50,resultado,0.0001);
    }




}
