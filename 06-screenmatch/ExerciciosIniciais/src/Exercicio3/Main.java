package Exercicio3;

public class Main {

    public static void main(String[] args) {


        ContaCorrente conta1 = new ContaCorrente();
        conta1.setSaldo(20000);
        conta1.consultarSaldo();
        conta1.sacar();
        conta1.depositar();
        conta1.cobrarTarifa();

    }
}
