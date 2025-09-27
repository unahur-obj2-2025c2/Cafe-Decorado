package ar.edu.unahur.obj2.decorator;

public class Main {
    public static void main(String[] args) {
        Cafe cafe = new Cafe(2000.0);
        Leche cafeConLeche = new Leche(cafe, true);
        Azucar cafeConLecheYAzucar = new Azucar(cafeConLeche, 2);

        // cafeConLecheYAzucar.mostrarPreDecorable();
        // System.out.println("------");
        // cafeConLecheYAzucar.motrarPostDecorable();

        // System.out.println(cafeConLecheYAzucar.precio());

        Cliente gerardo = new Cliente("Gerardo", 25000.00);
        gerardo.setPedido(cafeConLecheYAzucar);
        gerardo.paga();
        System.out.println(gerardo.getPlata());

        gerardo.setPedido(cafe);
        gerardo.paga();
        System.out.println(gerardo.getPlata());
    }
}
