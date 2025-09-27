package ar.edu.unahur.obj2.decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ClienteTest {
    @Test
    void testPaga() {
        Cafe cafe = new Cafe(2000.0);
        Leche cafeConLeche = new Leche(cafe, true);
        Azucar cafeConLecheYAzucar = new Azucar(cafeConLeche, 2);

        Cliente gerardo = new Cliente("Gerardo", 25000.00);
        gerardo.setPedido(cafeConLecheYAzucar);
        gerardo.paga();
        assertEquals(21700, gerardo.getPlata());
    }
}
