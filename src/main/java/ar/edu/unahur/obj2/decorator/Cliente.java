package ar.edu.unahur.obj2.decorator;

public class Cliente {
    private final String nombre;
    private Double plata;
    private Decorable pedido = new Cafe(0.00);

    public Cliente(String nombre, Double plata) {
        this.nombre = nombre;
        this.plata = plata;
    }

    public String getNombre() {
        return nombre;
    }

    public void setPedido(Decorable pedido) {
        this.pedido = pedido;
    }

    public void paga() {
        plata -= pedido.precio();
    }

    public Double getPlata() {
        return plata;
    }

}
