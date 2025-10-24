package View;

import Service.ServicoDiscente;

public class Principal {
    public static void main(String[] args) {
        ServicoDiscente servicoDiscente = new ServicoDiscente();
        servicoDiscente.testeDeConecxao();
    }
}