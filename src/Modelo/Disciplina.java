package Modelo;

public class Disciplina {
    private int id;
    private String curso;
    private String nome;
    private int vagas;

    public Disciplina(){}

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getVagas() {
        return vagas;
    }
    public void setVagas(int vagas) {
        this.vagas = vagas;
    }

    @Override
    public String toString() {
        return "Disciplina{" + "id=" + id + ", curso='" + curso + '\'' +
                ", nome='" + nome + '\'' + ", vagas=" + vagas + '}';
    }
}
