package ar.edu.unahur.obj2.decorator;

public class Cafe implements Decorable {

    private Double precio;

    public Cafe(Double precio) {
        this.precio = precio;
    }

    public void mostrar() {
        System.out.println("Cafe " + precio + " ");
    }

    @Override
    public void mostrarPreDecorable() {
        mostrar();
    }

    @Override
    public void motrarPostDecorable() {
        mostrar();
    }

    @Override
    public Double precio() {
        return precio;
    }

}
