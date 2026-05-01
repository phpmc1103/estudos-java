package Exercicio4;

//Crie uma classe NumerosPrimos com métodos como verificarPrimalidade() e listarPrimos(). Em seguida, crie duas subclasses,
//VerificadorPrimo e GeradorPrimo, que herdam da classe NumerosPrimos. Adicione um metodo específico para
//cada uma das subclasses, como verificarSeEhPrimo() para o VerificadorPrimo e gerarProximoPrimo() para o GeradorPrimo.

import java.util.Scanner;

public class NumerosPrimos {

    Scanner scan = new Scanner(System.in);

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    private int numero;
    private boolean ehPrimo = true;

    public void verificarPrimalidade() {
        if (numero <= 1) {
            ehPrimo = false;
        } else {
            for (int i = 2; i < numero; i++) {
                if (numero % i == 0) {
                    ehPrimo = false;
                    break;
                }
            }
            if (ehPrimo) {
                System.out.println("O número é primo");
            } else {
                System.out.println("O número nao é primo");
            }
        }
    }

    public void listarPrimos() {
        System.out.println("Escolha um número: ");
        int numero = scan.nextInt();
        for (int n = 2; n <= numero; n++) {
            boolean ehPrimo = true;
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    ehPrimo = false;
                    break;
                }
            }
            if (ehPrimo) {
                System.out.println(n);
        }


        }
    }
}




