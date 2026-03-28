package Exercicio5;

import java.util.ArrayList;

public class main {
    public static void main() {
        ArrayList<ContaBancaria> conta = new ArrayList<>();

        conta.add(new ContaBancaria(1, 200));
        conta.add(new ContaBancaria(2, 7500));
        conta.add(new ContaBancaria(3, 3265));
        conta.add(new ContaBancaria(4, 4533));
        conta.add(new ContaBancaria(5, 72143));
        conta.add(new ContaBancaria(6, 8673));
        conta.add(new ContaBancaria(7, 12465));
        conta.add(new ContaBancaria(8, 1233316));
        conta.add(new ContaBancaria(9, 12479));
        conta.add(new ContaBancaria(10, 72));
        conta.add(new ContaBancaria(11, 85629));

        ContaBancaria maiorSaldo = conta.get(0);

        for (ContaBancaria a : conta) {
            if (a.getSaldo() > maiorSaldo.getSaldo()) {
                maiorSaldo = a;
            }


        }
        System.out.println("O maior saldo de todas as conta bancárias é: " + maiorSaldo.getSaldo() + "R$");
    }
}
