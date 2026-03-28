package Exercicio3;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeDeProdutos = 0;
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getQuantidadeDeProdutos() {
        return quantidadeDeProdutos;
    }

    public Produto(String nome, int preco){
        this.nome = nome;
        this.preco =preco;
    }
}
