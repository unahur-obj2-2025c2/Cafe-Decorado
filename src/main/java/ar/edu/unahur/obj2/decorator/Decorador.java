package ar.edu.unahur.obj2.decorator;

public abstract class Decorador implements Decorable {

    private Decorable decorado;

    public Decorador(Decorable decorado) {
        this.decorado = decorado;
    }

    @Override
    public void motrarPostDecorable() {
        doMostrar();
        decorado.motrarPostDecorable();
    }

    @Override
    public void mostrarPreDecorable() {
        decorado.mostrarPreDecorable();
        doMostrar();
    }

    @Override
    public Double precio() {
        return doPrecio() + decorado.precio();
    }

    abstract public void doMostrar();

    abstract public Double doPrecio();

}
