package Ejercicio4;

public class Envio {

    private long peso;

    public Envio() {
    }

    public Envio(long peso) {
        this.peso = peso;
    }

    public long getPeso() {
        return peso;
    }

    public void setPeso(long peso) {
        this.peso = peso;
    }

    public double calcularCosto(){
        if (peso<=5){
            return 10;
        } else if (peso > 5 && peso <=20) {
            return 25;
        }else {
            return 50;
        }
    }
}
