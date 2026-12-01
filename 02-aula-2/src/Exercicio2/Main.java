package Exercicio2;


public class Main {
    public static void main(String[] args) {

        Cachorro cachorro1 = new Cachorro();
        Gato gato1 = new Gato();

        cachorro1.setNomeDoAnimal("Benji");
        gato1.setNomeDoAnimal("Norman");

        System.out.println("Animais emitam seus respectivos sons:");
        gato1.emitirSom();
        cachorro1.emitirSom();

        System.out.println("Agora façam o que fazem de melhor!");
        gato1.arranhaMoveis();
        cachorro1.abanarRabo();

        System.out.println("Donos, quais os nomes dos seus bichinhos");
        System.out.println("O nome do meu gato é: " +gato1.getNomeDoAnimal());
        System.out.println("O nome do meu cachorro é: " +cachorro1.getNomeDoAnimal());
    }
}
