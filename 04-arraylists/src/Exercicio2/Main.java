package Exercicio2;

//1-Crie um ArrayList de strings e utilize um loop foreach para percorrer e imprimir cada elemento da lista.
//2-Crie uma classe Animal e uma classe Cachorro que herda de Animal. Em seguida, crie um objeto da classe Cachorro e faça o casting para a classe Animal.
//3-Modifique o Exercício 2 para incluir uma verificação usando instanceof para garantir que o objeto seja do tipo correto antes de fazer o casting.
//4-Crie uma classe Produto com propriedades como nome e preço. Em seguida, crie uma lista de produtos e utilize um loop para calcular e imprimir o preço médio dos produtos.
//5-Crie uma interface Forma com um metodo calcularArea(). Implemente a interface em duas classes, por exemplo, Circulo e Quadrado. Em seguida, crie uma lista de formas (objetos da interface Forma) e utilize um loop para calcular e imprimir a área de cada forma.
//6-Crie uma classe ContaBancaria com propriedades como número da conta e saldo. Em seguida, crie uma lista de contas bancárias com diferentes saldos. Utilize um loop para encontrar e imprimir a conta com o maior saldo.

import Exercicio3.Produto;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> teste1 = new ArrayList<>();
        teste1.add(new String("Pedro"));
        teste1.add(new String("Julia"));
        teste1.add(new String("Felipe"));
        teste1.add(new String("Lucas"));
        for(String laco1 : teste1){
            System.out.println(laco1);
        }

        Cachorro cachorro1 = new Cachorro();
        //Animal animal1 = (Animal) cachorro1;
        //System.out.println(animal1,som());
        if(cachorro1 instanceof Animal animal1){
            System.out.println("Latido do cachorro: "+animal1.som());
        }

        ArrayList<Produto> produtos  = new ArrayList<>();
        Produto produto1 = new Produto("Boia", 20);
        Produto produto2 = new Produto("Esteira", 2500);
        Produto produto3 = new Produto("Caderno", 12);
        produtos.add(produto1);
        produtos.add(produto2);
        produtos.add(produto3);
        for(Produto preco : produtos){
            System.out.println("Preço médio de todos os Produtos: " +preco);
        }

    }
}
