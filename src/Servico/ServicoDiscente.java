package Servico;

import Modelo.Discente;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ServicoDiscente {
    private static final String ENDERECO_API = "https://rmi6vdpsq8.execute-api.us-east-2.amazonaws.com/msAluno"; //edd do microsserviço DISCENTE

    public List<Discente> obterDiscentes(){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest requisicao = HttpRequest.newBuilder(URI.create(ENDERECO_API)).uri(URI.create(ENDERECO_API)).GET().build();

        try{
            HttpResponse<String> resposta = client.send(requisicao, HttpResponse.BodyHandlers.ofString());

            if (resposta.statusCode() == 200){
                String corpoJson = resposta.body();

                Gson gson = new Gson();
                Type tipoLista = new TypeToken<List<Discente>>(){}.getType(); //entender*/*/*/*/*/*/*/*/*/*//*/*/*/*//*/*/*/*/*/*/*//*/*
                List<Discente> discentes = gson.fromJson(corpoJson, tipoLista);
                return discentes;
            } else {
                System.out.println("Erro: código de resposta " + resposta.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Erro ao conectar com serviço de discentes: " + e.getMessage());
        }
        return null;
    }
}
