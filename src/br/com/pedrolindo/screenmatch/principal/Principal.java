package br.com.pedrolindo.screenmatch.principal;
import br.com.pedrolindo.screenmatch.calculo.CalculadoraDeTempo;
import br.com.pedrolindo.screenmatch.calculo.FiltroRecomendacao;
import br.com.pedrolindo.screenmatch.modelos.Episodio;
import br.com.pedrolindo.screenmatch.modelos.Filme;
import br.com.pedrolindo.screenmatch.modelos.Serie;
import br.com.pedrolindo.screenmatch.modelos.Titulo;

import java.util.ArrayList;


public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("O poderoso chefão", 1970);
        meuFilme.setDuracaoEmMinutos(180);
        System.out.println("Duração do filme: " +meuFilme.getDuracaoEmMinutos());


        meuFilme.exibeFichaTecnica();
        meuFilme.avalia(8);
        meuFilme.avalia(5);
        meuFilme.avalia(1);
        System.out.println("Total de avaliações: " + meuFilme.getTotalDeAvaliacoes());
        System.out.println(meuFilme.pegaMedia());
        //meuFilme.somaDasAvaliacoes = 10;
        //meuFilme.totalDeAvaliacoes = 1;
        //System.out.println(meuFilme.pegaMedia());

        Serie lost = new Serie("Lost", 2000);
        lost.exibeFichaTecnica();
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(10);
        lost.setMinutosPorEpisodio(50);
        System.out.println("Duração da Série: " + lost.getDuracaoEmMinutos());

        Filme outroFilme = new Filme("Avatar 2", 2023);
        outroFilme.setDuracaoEmMinutos(200);


        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(meuFilme);
        calculadora.inclui(outroFilme);
        calculadora.inclui(lost);
        System.out.println(calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.fitlra(meuFilme);

        Episodio episodio1 = new Episodio();
        episodio1.setNumero(1);
        episodio1.setSerie(lost);
        episodio1.setTotalVisualizacoes(300);
        filtro.fitlra(episodio1);

        var filmeDoPaulo = new Filme("Dogville", 2003);
        filmeDoPaulo.setDuracaoEmMinutos(200);
        filmeDoPaulo.avalia(10);

        ArrayList<Titulo> lista = new ArrayList<>();
        lista.add(filmeDoPaulo);
        lista.add(meuFilme);
        lista.add(outroFilme);
        lista.add(lost);
        System.out.println("Tamanho da lista: "+ lista.size()+ " Filmes");
        System.out.println("Primeiro filme: "+ lista.get(0).getNome());
        System.out.println(lista);
        System.out.println("toString do filme "+ lista.get(0).toString());












    }
}