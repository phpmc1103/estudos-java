package Exercicio1;

//Crie uma classe Pessoa com atributos como nome, idade, e um metodo toString que represente esses atributos.
//No metodo "main" da classe Principal, crie um ArrayList de Pessoa chamado listaDePessoas.
//Adicione pelo menos três pessoas à lista utilizando o metodo add.
//Imprima o tamanho da lista utilizando o metodo size.
//Imprima a primeira pessoa da lista utilizando o metodo get.
//Imprima a lista completa

public class Pessoa {
    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString(){
        return nome + " "+  idade +" anos";
    }

}
