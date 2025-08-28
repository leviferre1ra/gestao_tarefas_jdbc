package Entities;

public class Tarefa {

    private Integer id;
    private String nome;
    private String status;
    private String categoria;

    public Tarefa(Integer id, String nome, String status, String categoria) {
        this.id = id;
        this.nome = nome;
        this.status = status;
        this.categoria = categoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setDescricao(String categoria) {
        this.categoria = categoria;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Tarefa Id = " + id +
                " | Nome = " + nome +
                " | Status = " + status +
                " | Categoria = " + categoria;
    }
}
