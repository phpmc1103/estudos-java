package Exercicio6;
//Crie uma interface Vendavel com métodos para calcular o preço total de um produto com base
// na quantidade comprada e aplicar descontos. Implemente essa interface nas classes
// Produto e Servico, cada uma fornecendo a sua própria lógica de cálculo de preço.

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto();
        Servico servico = new Servico();

        produto.setPreco(200);
        System.out.println("Produto com desconto: " +produto.aplicarDesconto(25));
        System.out.println("Preço total do produto: " +produto.calcularPrecoTotal(15));
        servico.setPreco(150);
        System.out.println("Serviço com desconto: " +servico.aplicarDesconto(10));
        System.out.println("Preço total do serviço: " +servico.calcularPrecoTotal(1));
    }
}
