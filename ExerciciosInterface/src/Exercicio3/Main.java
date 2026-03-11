package Exercicio3;

//Crie uma classe TabuadaMultiplicacao
//que implementa uma interface Tabuada com o metodo mostrarTabuada() para exibir a
//tabuada de um número. A classe deve receber o número como parâmetro.

public class Main {
    public static void main(String[] args) {

        TabuadaMultiplicacao numero1 = new TabuadaMultiplicacao();

        numero1.setNumero(2);
        numero1.mostrarTabuada();

    }
}
