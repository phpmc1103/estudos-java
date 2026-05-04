package br.com.pedrolindo.screenmatch.modelos;

import br.com.pedrolindo.screenmatch.calculo.Classificavel;
import br.com.pedrolindo.screenmatch.modelo.exception.ErroDeAno;
import com.google.gson.annotations.SerializedName;

public class Titulo implements Classificavel, Comparable<Titulo> {

    protected String nome;
    private int anoDeLancamento;
    private boolean incluidoNoPlano;

    public Titulo(TitulosOMDB meuTituloOMDB) {
        this.nome = meuTituloOMDB.title();

        if (meuTituloOMDB.year().length() > 4) {
            throw  new ErroDeAno("Erro na impressão do ano.");

        }
        this.anoDeLancamento = Integer.valueOf(meuTituloOMDB.year());
        this.duracaoEmMinutos = Integer.valueOf(meuTituloOMDB.runtime().substring(0, 3));
    }

    public double getSomaDasAvaliacoes() {
        return somaDasAvaliacoes;
    }

    private double somaDasAvaliacoes;
    private int totalDeAvaliacoes;
    private int duracaoEmMinutos;

    public Titulo(String nome, int anoDeLancamento) {
        this.nome = nome;
        this.anoDeLancamento = anoDeLancamento;
    }

    public String getNome() {
        return nome;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public boolean isIncluidoNoPlano() {
        return incluidoNoPlano;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public int getTotalDeAvaliacoes() {
        return totalDeAvaliacoes;
    }



    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public void setIncluidoNoPlano(boolean incluidoNoPlano) {
        this.incluidoNoPlano = incluidoNoPlano;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void exibeFichaTecnica(){
        System.out.println("Nome do filme: " + nome);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
    }
    @Override
    public int getClassificacao() {
        return (int) pegaMedia() / 2;
    }

    public void avalia(double nota){
        somaDasAvaliacoes += nota;
        totalDeAvaliacoes++;
    }

    public double pegaMedia(){
        return this.somaDasAvaliacoes / totalDeAvaliacoes;
    }

    @Override
    public int compareTo(Titulo outroTitulo) {
        return this.getNome().compareTo(outroTitulo.getNome());
    }

    @Override
    public String toString() {
        return "(Filme: "+ nome + ", Data de Lançamento=" + anoDeLancamento +", Duração em minutos: "+duracaoEmMinutos+ ")";
    }
}