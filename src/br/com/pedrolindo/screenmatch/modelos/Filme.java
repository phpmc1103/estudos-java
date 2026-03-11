package br.com.pedrolindo.screenmatch.modelos;


import br.com.pedrolindo.screenmatch.calculo.Classificavel;

public class Filme extends Titulo implements Classificavel {
    public String diretor;

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    @Override
    public int getClassificacao() {
        return (int) pegaMedia() / 2;
    }
}
