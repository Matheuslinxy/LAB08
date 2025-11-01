package Principal;

import Geométricas.Circulo;
import Geométricas.Forma;
import Geométricas.Quadrado;
import Geométricas.Triangulo;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Forma> formas = new ArrayList<>();

        formas.add(new Circulo(4.5));
        formas.add(new Quadrado(6));
        formas.add(new Triangulo(5, 8));

        for (Forma f : formas) {
            f.desenhar();
            System.out.println("➡️ Área: " + f.calcularArea());
            System.out.println("--------------------------------");
        }
    }
}
