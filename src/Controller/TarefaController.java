package Controller;

import Entities.DB;
import Entities.Tarefa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarefaController {

    public String insert(String id_tarefa, String nm_tarefa, String nm_status_tarefa, String nm_descricao_tarefa){
        String query = "INSERT INTO tb_tarefa (id_tarefa, nm_tarefa, nm_status_tarefa, nm_descricao_tarefa) VALUES(?,?,?,?)";

        try(var conexao = DB.conectar()){

            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, id_tarefa);
            stmt.setString(2, nm_tarefa);
            stmt.setString(3, nm_status_tarefa);
            stmt.setString(4, nm_descricao_tarefa);
            stmt.execute();

            return "Gravado com sucesso!";

        } catch (Exception e){
            return e.getMessage();
        }
    }

    public String select() {
        String query = "SELECT * FROM tb_consulta";
        List<Tarefa> tarefas = new ArrayList<>();

        try (var conexao = DB.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tarefas.add(new Tarefa(rs.getString("id_tarefa"), rs.getString("nm_tarefa"), rs.getString("nm_status_tarefa"), rs.getString("nm_descricao_tarefa")));
            }

            return tarefas.toString();
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String update(Integer id_tarefa, String nm_tarefa, String nm_status_tarefa, String nm_descricao_tarefa){
        String query = "UPDATE tb_tarefa SET nm_tarefa = ?, nm_status_tarefa = ?, nm_descricao_tarefa = ? WHERE id_tarefa = ?";

        try(var conexao = DB.conectar()){
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, nm_tarefa);
            stmt.setString(2, nm_status_tarefa);
            stmt.setString(3, nm_descricao_tarefa);
            stmt.setString(4, String.valueOf(id_tarefa));
            stmt.execute();

            return "Atualizado com sucesso!";

        } catch (Exception e){
            return e.getMessage();
        }
    }

    public String delete(Integer id_tarefa){
        String query = "DELETE FROM tb_tarefa WHERE id_tarefa = ?";

        try(var conexao = DB.conectar()){
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, String.valueOf(id_tarefa));
            stmt.execute();

            return "Atualizado com sucesso!";

        } catch (Exception e){
            return e.getMessage();
        }
    }

}
