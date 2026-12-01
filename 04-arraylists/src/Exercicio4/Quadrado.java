package Exercicio4;

public class Quadrado implements Forma {

    private double altura;
    private double largura;

    public Quadrado(double altura, double largura){
        this.altura = altura;
        this.largura = largura;
    }
    public double calcularArea(){
        return (altura*largura);
    }
}
