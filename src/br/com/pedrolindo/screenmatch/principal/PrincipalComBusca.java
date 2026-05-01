package br.com.pedrolindo.screenmatch.principal;

import br.com.pedrolindo.screenmatch.modelo.exception.ErroDeAno;
import br.com.pedrolindo.screenmatch.modelos.Titulo;
import br.com.pedrolindo.screenmatch.modelos.TitulosOMDB;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class PrincipalComBusca {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner scan = new Scanner(System.in);
        System.out.println("Digite um filme para busca");
        var leitura = scan.nextLine();
        var endereco = "http://www.omdbapi.com/?t=" + leitura.replace(" ","+") + "&apikey=86c02e1a";

        try{
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endereco))
                    .build();
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();
            System.out.println(json);


            Gson gson = new GsonBuilder()
                    .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                    .create();
            //Titulo meuTitulo = gson.fromJson(json, Titulo.class);
            TitulosOMDB meuTituloOMDB = gson.fromJson(json, TitulosOMDB.class);
            System.out.println(meuTituloOMDB);

            Titulo meuTitulo = new Titulo(meuTituloOMDB);
            System.out.println("Titulo já convertido");
            System.out.println(meuTitulo);
        }catch (NumberFormatException e){
            System.out.println("Aconteceu um erro: "+e.getMessage());
        }catch (ErroDeAno e){
            System.out.println(e.getMessage());
        }
    }
}
