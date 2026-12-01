package Exercicio5;

public class ProdutoFisico implements Calculavel{
    public void setPreco(double preco) {
        this.preco = preco;
    }
    private double preco;

    public void setTaxa(int taxa) {
        this.taxa = taxa;
    }
    public int taxa;

    public double calcularPrecoFinal(){
        return preco + taxa;
    }
}
