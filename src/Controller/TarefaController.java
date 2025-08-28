package Controller;

import Entities.DB;
import Entities.Tarefa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarefaController {

    public String insert( String nm_tarefa, String nm_status_tarefa, String nm_categoria_tarefa){
        String query = "INSERT INTO tb_tarefa (nm_tarefa, nm_status_tarefa, nm_categoria_tarefa) VALUES(?,?,?)";

        try(var conexao = DB.conectar()){

            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, nm_tarefa);
            stmt.setString(2, nm_status_tarefa);
            stmt.setString(3, nm_categoria_tarefa);
            stmt.execute();

            return "Gravado com sucesso!";

        } catch (Exception e){
            return e.getMessage();
        }
    }

    public String select() {
        String query = "SELECT * FROM tb_tarefa";
        List<Tarefa> tarefas = new ArrayList<>();

        try (var conexao = DB.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tarefas.add(new Tarefa(rs.getInt("id_tarefa"), rs.getString("nm_tarefa"), rs.getString("nm_status_tarefa"), rs.getString("nm_categoria_tarefa")));
            }

            return tarefas.toString();
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String selectPorCategoria(String nm_categoria_tarefa) {
        String query = "SELECT * FROM tb_tarefa WHERE nm_categoria_tarefa = ?";
        List<Tarefa> tarefas = new ArrayList<>();

        try (var conexao = DB.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, nm_categoria_tarefa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tarefas.add(new Tarefa(rs.getInt("id_tarefa"), rs.getString("nm_tarefa"), rs.getString("nm_status_tarefa"), rs.getString("nm_categoria_tarefa")));
            }

            return tarefas.toString();
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String selectPorStatus(String nm_status_tarefa) {
        String query = "SELECT * FROM tb_tarefa WHERE nm_status_tarefa = ?";
        List<Tarefa> tarefas = new ArrayList<>();

        try (var conexao = DB.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, nm_status_tarefa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tarefas.add(new Tarefa(rs.getInt("id_tarefa"), rs.getString("nm_tarefa"), rs.getString("nm_status_tarefa"), rs.getString("nm_categoria_tarefa")));
            }

            return tarefas.toString();
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String update(Integer id_tarefa, String nm_tarefa, String nm_status_tarefa, String nm_categoria_tarefa){
        String query = "UPDATE tb_tarefa SET nm_tarefa = ?, nm_status_tarefa = ?, nm_categoria_tarefa = ? WHERE id_tarefa = ?";

        try(var conexao = DB.conectar()){
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, nm_tarefa);
            stmt.setString(2, nm_status_tarefa);
            stmt.setString(3, nm_categoria_tarefa);
            stmt.setInt(4, id_tarefa);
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
            stmt.setInt(1, id_tarefa);
            stmt.execute();

            return "Deletado com sucesso!";

        } catch (Exception e){
            return e.getMessage();
        }
    }

}
