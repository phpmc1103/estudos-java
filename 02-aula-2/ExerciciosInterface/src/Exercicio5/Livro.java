package Exercicio5;

public class Livro implements Calculavel{
    public void setPreco(double preco) {
        this.preco = preco;
    }
    private double preco;

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }
    private double desconto;

    public double calcularPrecoFinal(){
        return preco - (preco * desconto/100);
    }
}
