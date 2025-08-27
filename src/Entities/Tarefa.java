package Entities;

public class Tarefa {

    private String id;
    private String nome;
    private String status;
    private String descricao;

    public Tarefa(String id, String nome, String status, String descricao) {
        this.id = id;
        this.nome = nome;
        this.status = status;
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Tarefa{");
        sb.append("descricao='").append(descricao).append('\'');
        sb.append(", id='").append(id).append('\'');
        sb.append(", nome='").append(nome).append('\'');
        sb.append(", status='").append(status).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
