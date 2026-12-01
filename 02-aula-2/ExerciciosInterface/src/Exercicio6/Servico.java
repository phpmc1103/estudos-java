package Exercicio6;

public class Servico implements Vendavel {

    private double preco;

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public double calcularPrecoTotal(int quantidade) {
        double total = preco * quantidade;
        return total + (total * 0.05);
    }

    @Override
    public double aplicarDesconto(double percentual) {
        return preco - (preco * percentual / 100);
    }

}