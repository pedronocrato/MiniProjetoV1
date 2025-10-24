package View;

import Modelo.Discente;
import Modelo.Disciplina;
import Modelo.Livro;
import Servico.ServicoBiblioteca;
import Servico.ServicoDiscente;
import Servico.ServicoDisciplina;

import java.util.List;

public class Principal {
    public static void main(String[] args) {

                            //Discentes
        ServicoDiscente servicoDiscente = new ServicoDiscente();
        List<Discente> discentes = servicoDiscente.obterDiscentes();

        if (discentes != null) {
            System.out.println("Lista de discentes:");
            for (Discente discente : discentes) {
                System.out.println(discente);
            }
        } else {
            System.out.println("Nenhum dado coletado");
        }

        System.out.println("\n--------------------Pula Linha--------------------\n");

                            //Disciplinas
        ServicoDisciplina servicoDisciplina = new ServicoDisciplina();
        List<Disciplina> disciplinas = servicoDisciplina.obterDisciplinas();

        if(disciplinas != null){
            System.out.println("Lista de discplinas: ");
            for (Disciplina disciplina : disciplinas) {
                System.out.println(disciplina);
            }
        } else {
            System.out.println("Nenhum dado coletado");
        }

        System.out.println("\n--------------------Pula Linha--------------------\n");

                            //Livros
        ServicoBiblioteca servicoBiblioteca = new ServicoBiblioteca();
        List<Livro> livros = servicoBiblioteca.obterLivros();

        if(livros != null){
            System.out.println("Lista de livros: ");
            for (Livro livro : livros) {
                System.out.println(livro);
            }
        } else {
            System.out.println("Nenhum dado coletado");
        }


    }
}