package Exercicio4;

public class Circulo implements Forma{
    private double pi = 3.14;
    private double raio;

    public Circulo(double raio){
        this.raio = raio;
    }

    public double calcularArea(){
        return (pi* (raio*raio));
    }
}
