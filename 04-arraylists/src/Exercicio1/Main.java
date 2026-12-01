package Exercicio1;

//Crie uma classe Pessoa com atributos como nome, idade, e um metodo toString que represente esses atributos.
//No metodo "main" da classe Principal, crie um ArrayList de Pessoa chamado listaDePessoas.
//Adicione pelo menos três pessoas à lista utilizando o metodo add.
//Imprima o tamanho da lista utilizando o metodo size.
//Imprima a primeira pessoa da lista utilizando o metodo get.
//Imprima a lista completa

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa();
        pessoa1.setIdade(23);
        pessoa1.setNome("Pedro");
        System.out.println(pessoa1);

        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();

        Pessoa p1 = new Pessoa();
        p1.setNome("Gabriel");
        p1.setIdade(226);
        Pessoa p2 = new Pessoa();
        p2.setNome("Miguel");
        p2.setIdade(327);
        Pessoa p3 = new Pessoa();
        p3.setNome("Natanael");
        p3.setIdade(472);
        listaDePessoas.add(p1);
        listaDePessoas.add(p2);
        listaDePessoas.add(p3);

        System.out.println(listaDePessoas.size());
        System.out.println(listaDePessoas.get(0));
        System.out.println(listaDePessoas);





    }
}
