import Exercicio4.Forma;
import Exercicio4.Triangulo;
import Exercicio4.Quadrado;
import Exercicio4.Circulo;

import java.util.ArrayList;

public class main {
    public static void main() {

        ArrayList<Forma> formas = new ArrayList<>();
        Triangulo triangulo1 = new Triangulo(10, 20);
        Quadrado quadrado1 = new Quadrado(30, 30);
        Circulo circulo1 = new Circulo(45);
        formas.add(triangulo1);
        formas.add(quadrado1);
        formas.add(circulo1);

        for (Forma f : formas) {
            System.out.println(f.calcularArea() + " é a Área do " + f.getClass().getSimpleName());
        }
    }
}