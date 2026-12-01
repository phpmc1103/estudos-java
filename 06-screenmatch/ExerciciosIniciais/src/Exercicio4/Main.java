package Exercicio4;

public class Main {
    public static void main(String[] args) {

        NumerosPrimos numero1 = new NumerosPrimos();
        NumerosPrimos numero2 = new NumerosPrimos();

        numero1.setNumero(7);
        numero2.setNumero(9);
        numero1.verificarPrimalidade();
        numero2.verificarPrimalidade();
        numero1.listarPrimos();
    }
}
