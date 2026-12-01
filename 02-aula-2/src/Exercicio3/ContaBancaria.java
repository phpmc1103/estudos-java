package Exercicio3;

//Crie uma classe ContaBancaria com métodos para realizar operações bancárias como depositar(), sacar() e consultarSaldo().
//Em seguida, crie uma subclasse ContaCorrente que herda da classe ContaBancaria.
// Adicione um Metodo específico para a subclasse, como cobrarTarifaMensal(), que desconta uma tarifa mensal da conta corrente.

import java.util.Scanner;

public class ContaBancaria {

    private double saque;
    private double deposito;
    private double saldo;
    Scanner scan = new Scanner(System.in);

    public double getSaque() {
        return saque;
    }

    public void setSaque(double saque) {
        this.saque = saque;
    }

    public double getDeposito() {
        return deposito;
    }

    public void setDeposito(double deposito) {
        this.deposito = deposito;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(){
        System.out.println("Quanto gostaria de depositar:");
        deposito = scan.nextDouble();
        this.saldo += deposito;
    }
    public void sacar(){
        System.out.println("Quanto gostaria de sacar:");
         saque = scan.nextDouble();
        this.saldo -= saque;
        System.out.println("Seu novo saldo é de: " +saldo+ "R$");
    }
    public void consultarSaldo(){
        System.out.println("Seu saldo é de: " +saldo+ "R$");

    }
}
