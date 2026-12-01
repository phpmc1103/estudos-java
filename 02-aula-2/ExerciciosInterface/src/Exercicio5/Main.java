package Exercicio5;
//Crie uma interface Calculavel com um metodo double calcularPrecoFinal().
// Implemente essa interface nas classes Livro e ProdutoFisico
// cada uma retornando o preço final considerando descontos ou taxas adicionais.

public class Main {
    public static void main(String[] args) {
        Livro produto1 = new Livro();
        ProdutoFisico produto2 = new ProdutoFisico();

        produto1.setPreco(250);
        produto2.setPreco(250);

        produto1.setDesconto(10);
        produto2.setTaxa(25);
        System.out.println("O Livro com desconto sai: " +produto1.calcularPrecoFinal() +"R$");
        System.out.println("O produto físico sai no valor de " +produto2.calcularPrecoFinal() +"R$ com a taxa de entrega.");
    }
}
