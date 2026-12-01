import Exercicio3.Produto;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Produto> produtos = new ArrayList<>();

        Produto produto1 = new Produto("Teclado", 359);
        Produto produto2 = new Produto("Mouse", 700);
        Produto produto3 = new Produto("Monitor", 1599);

        produtos.add(produto1);
        produtos.add(produto2);
        produtos.add(produto3);

        double somaDePrecos = 0;
        for (Produto p : produtos) {
            somaDePrecos += p.getPreco();
            System.out.println(p.getNome());
        }
        double media = somaDePrecos / produtos.size();
        System.out.println("Preço Médio dos produtos:  " + media + "R$");

    }
}

