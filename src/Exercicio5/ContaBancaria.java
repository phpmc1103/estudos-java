package Exercicio5;

public class ContaBancaria {
    private int numeroDeConta;
    private double saldo;

    public int getNumeroDeConta() {
        return numeroDeConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public ContaBancaria(int numeroDeConta, double saldo){
        this.numeroDeConta = numeroDeConta;
        this.saldo = saldo;
    }
}
