package Exercicio1;

public class Main {
    public static void main(String[] args) {

        ModeloCarro carro1 = new ModeloCarro();

        carro1.setModelo("Sandero");
        carro1.nome();
        carro1.setAno1(2020);
        carro1.setPrecoDoAno1(38000);
        carro1.setAno2(2021);
        carro1.setPrecoDoAno2(46000);
        carro1.setAno3(2022);
        carro1.setPrecoDoAno3(61000);
        carro1.precosMedios();
        carro1.calcular();


    }
}
