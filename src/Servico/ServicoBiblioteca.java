package Servico;

import Modelo.Livro;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ServicoBiblioteca {
    private static final String ENDERECO_API =   "https://qiiw8bgxka.execute-api.us-east-2.amazonaws.com/acervo/biblioteca";

    public List<Livro> obterLivros() {
        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest requisicao = HttpRequest.newBuilder().uri(URI.create(ENDERECO_API)).GET().build();

        try {
            HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());

            if(resposta.statusCode() == 200) {
                String corpoJson = resposta.body();

                Gson gson = new Gson();
                Type tipoLista = new TypeToken<List<Livro>>(){}.getType();
                List<Livro> livros = gson.fromJson(corpoJson, tipoLista);

                return livros;
            } else  {
                System.out.println("Erro: código de resposta " + resposta.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Erro ao conectar com serviço de biblioteca: " + e.getMessage());
        }
        return null;
    }

}
