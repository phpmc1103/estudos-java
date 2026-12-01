package Exercicio2;

public class CalculadoraSalaRetangular implements CalculoGeometrico {
    private double altura;
    private double largura;

    public double getLargura() {
        return largura;
    }
    public void setLargura(double largura) {
        this.largura = largura;
    }
    public void setAltura(double altura){
        this.altura = altura;
    }
    public double getAltura() {
        return altura;
    }

    public double calcularArea(){
        double area = this.altura * this.largura;
        return area;
    }
    public double calcularPerimetro(){
        double perimetro = (this.altura * 2) + (this.largura * 2);
        return perimetro;
    }

}

