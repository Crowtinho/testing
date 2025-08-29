package Ejercicio4;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class EnvioTest {

    private Envio envio;

    @Before
    public void en(){
        envio = new Envio();
    }

    @Test
    public void hasta5(){
        envio.setPeso(5);
        double costo = envio.calcularCosto();
        assertEquals(10, costo,0.0001);
    }

    @Test
    public void des5has20(){
        envio.setPeso(15);
        double costo = envio.calcularCosto();
        assertEquals(25, costo, 0.0001);
    }

    @Test
    public void mas20(){
        envio.setPeso(25);
        double costo = envio.calcularCosto();
        assertEquals(50,costo,0.0001);
    }
}
