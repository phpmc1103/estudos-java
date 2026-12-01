package Exercicio1;

import java.util.concurrent.Callable;

//Crie uma classe ConversorMoeda que implementa uma interface ConversaoFinanceira com o
// metodo converterDolarParaReal() para converter um valor em dólar para reais.
// A classe deve receber o valor em dólar como parâmetro.
public class Main {

    public static void main(String[] args) {
    ConversorMoeda dinhero = new ConversorMoeda();
    dinhero.setValor(500);

    System.out.println("Valor convertido para reais: " +dinhero.converterDolarParaReal());
    }

}
