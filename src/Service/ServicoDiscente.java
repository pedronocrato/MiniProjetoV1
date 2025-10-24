package Service;

import Util.HttpClientUtil;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ServicoDiscente {
    private static final String ENDERECO_API = "https://rmi6vdpsq8.execute-api.us-east-2.amazonaws.com/msAluno"; //edd do microsserviço DISCENTE

    public void testeDeConecxao(){
        HttpClient cliente = HttpClient.newHttpClient(); //criação cliente http

        HttpRequest requisicao = HttpRequest.newBuilder().uri(URI.create(ENDERECO_API)).GET().build();

        try {
            HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());
            System.out.println("Código de status: " + resposta.statusCode());
            System.out.println("Dados discentes:");
            System.out.println(resposta.body());
        } catch (IOException | InterruptedException e) {
            System.out.println("Erro 404" + e.getMessage()); //erro 404: dito em sala hoje (23/10), página não encontrada
        }
    }
}
