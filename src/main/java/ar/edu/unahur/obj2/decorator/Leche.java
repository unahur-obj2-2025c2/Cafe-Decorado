package ar.edu.unahur.obj2.decorator;

public class Leche extends Decorador {

    private Boolean caliente;

    public Leche(Decorable decorado, Boolean caliente) {
        super(decorado);
        this.caliente = caliente;
    }

    @Override
    public void doMostrar() {
        System.out.print(" Leche ");
        if (caliente) {
            System.out.println("caliente ");
        } else {
            System.out.println("fria ");
        }
    }

    @Override
    public Double doPrecio() {
        return caliente ? 800.00 : 5000;
    }

}
