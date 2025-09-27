package ar.edu.unahur.obj2.decorator;

public class Azucar extends Decorador {

    private Integer cantidad;

    public Azucar(Decorable decorado, Integer cantidad) {
        super(decorado);
        this.cantidad = cantidad;
    }

    @Override
    public void doMostrar() {
        System.out.println("Azucar " + cantidad + " cucharadas.");
    }

    @Override
    public Double doPrecio() {
        return 250.00 * cantidad;
    }

}
