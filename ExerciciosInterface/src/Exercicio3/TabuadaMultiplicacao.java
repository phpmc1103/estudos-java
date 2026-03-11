package Exercicio3;

public class TabuadaMultiplicacao implements Tabuada {

    public void setNumero(int numero) {
        this.numero = numero;
    }

    private int numero;


    public void mostrarTabuada(){

        for (int i = 1; i <= 10; i++) {
            int soma = this.numero * i;
            System.out.println(this.numero+ " x " +i + " = "+soma);

        }
    }

}
