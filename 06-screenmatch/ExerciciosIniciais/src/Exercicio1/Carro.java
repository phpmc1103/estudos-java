package Exercicio1;

//Crie uma classe Carro com métodos para representar um modelo específico ao longo de três anos.
// Implemente métodos para definir o nome do modelo, os preços médios para cada ano, e calcular e exibir o menor e o maior preço.
// Adicione uma subclasse ModeloCarro para criar instâncias específicas,
// utilizando-a na classe principal para definir preços e mostrar informações.


public class Carro {
    private int ano1 ;
    private int ano2;
    private int ano3;
    private double precoDoAno1;
    private double precoDoAno2;
    private double precoDoAno3;
    private double maiorPreco;
    private double menorPreco;
    protected String modelo;


    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void nome() {
        System.out.println("Nome do modelo: " + modelo);
    }

    public void setAno3(int ano3) {
        this.ano3 = ano3;
    }

    public void setAno1(int ano1) {
        this.ano1 = ano1;
    }

    public void setAno2(int ano2) {
        this.ano2 = ano2;
    }

    public void setPrecoDoAno1(double precoDoAno1) {
        this.precoDoAno1 = precoDoAno1;
    }

    public void setPrecoDoAno2(double precoDoAno2) {
        this.precoDoAno2 = precoDoAno2;
    }

    public void setPrecoDoAno3(double precoDoAno3) {
        this.precoDoAno3 = precoDoAno3;
    }


    public void calcular(){

        maiorPreco = precoDoAno1;
        menorPreco = precoDoAno1;

        if (precoDoAno2 > maiorPreco){
            maiorPreco = precoDoAno2;
        }if (precoDoAno3 > maiorPreco) {
            maiorPreco = precoDoAno3;
        } if (precoDoAno2 < menorPreco){
            menorPreco = precoDoAno2;
        } if (precoDoAno3 < menorPreco) {
             menorPreco = precoDoAno3;
        }
        System.out.println("O maior preço é: " +maiorPreco);
        System.out.println("O menor preço é: " +menorPreco);
    }
    public void precosMedios(){
        System.out.printf("""
                Preço em %d: %.2f R$
                Preço em %d: %.2f R$
                Preço em %d: %.2f R$
                 """,ano1,precoDoAno1,ano2,precoDoAno2,ano3,precoDoAno3);
    }

    }


