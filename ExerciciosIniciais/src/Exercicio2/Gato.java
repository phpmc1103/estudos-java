package Exercicio2;

import java.sql.SQLOutput;

public class Gato extends Animal{

    @Override
    public void emitirSom(){
        System.out.println("Miau");
    }

    public void arranhaMoveis(){
        System.out.println("O gato esta arranhando os moveis");
    }
}
