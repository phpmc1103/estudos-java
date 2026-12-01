package Exercicio3;

public class ContaCorrente extends ContaBancaria{
    public double tarifa;

    public double getTarifa(){
        return tarifa;
    }

    public void cobrarTarifa(){

        tarifa = getDeposito() * 0.099;
          double novoSaldo = getSaldo() - tarifa;
          setSaldo(novoSaldo);
        System.out.println("A taxa cobrada foi de: " +tarifa+ "R$");
            System.out.println("O Seu saldo após a tarifa é de: " +getSaldo());
        }

    }
