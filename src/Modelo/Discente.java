package Modelo;

public class Discente {
    private int id;
    private String nome;
    private String curso;
    private String modalidade;
    private String status;

    public Discente(){}

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getModalidade() {
        return modalidade;
    }
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Discente{" +
                "id=" + id + ", nome='" + nome + '\'' + ", curso='" + curso + '\'' +
                ", modalidade='" + modalidade + '\'' + ", status='" + status + '\'' + '}';
    }
}
