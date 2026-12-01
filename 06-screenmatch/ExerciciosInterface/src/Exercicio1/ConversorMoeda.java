package Exercicio1;

public class ConversorMoeda implements ConversaoFinanceira {

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    private double valor;

    public double converterDolarParaReal(){
        return this.valor * 5.28;

    }
}
