package Servico;

import com.google.gson.Gson;
import Modelo.Disciplina;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ServicoDisciplina {
    private static final String ENDERECO_API = "https://sswfuybfs8.execute-api.us-east-2.amazonaws.com/disciplinaServico/msDisciplina";

    public List<Disciplina> obterDisciplinas() {
        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest requisicao = HttpRequest.newBuilder().uri(URI.create(ENDERECO_API)).GET().build();

        try {
            HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());

            if (resposta.statusCode() == 200) {
                String corpoJson = resposta.body();

                Gson gson = new Gson();
                Type tipoLista = new TypeToken<List<Disciplina>>() {
                }.getType(); //entender*/*/*/*/*/*/*/*/*/*//*/*/*/*//*/*/*/*/*/*/*//*/*
                List<Disciplina> disciplinas = gson.fromJson(corpoJson, tipoLista);
                return disciplinas;
            } else {
                System.out.println("Erro: código de resposta " + resposta.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Erro ao conectar com serviço de disciplinas: " + e.getMessage());
        }
        return null;
    }
}