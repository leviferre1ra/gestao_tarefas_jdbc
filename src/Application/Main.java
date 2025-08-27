package Application;

import Controller.TarefaController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TarefaController tarefa = new TarefaController();

        System.out.println("Entre com os dados para INSERIR: ");
        System.out.print("id_tarefa: ");
        String id = sc.nextLine();
        System.out.print("nm_tarefa: ");
        String nome = sc.nextLine();
        System.out.print("nm_status_tarefa: ");
        String status = sc.nextLine();
        System.out.print("nm_descricao_tarefa: ");
        String descricao = sc.nextLine();

        tarefa.insert(id,nome,status,descricao);

    }
}
