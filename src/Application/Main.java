package Application;

import Controller.TarefaController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TarefaController tarefa = new TarefaController();
        boolean continuar = true;

        while (continuar) {
            System.out.println("ESCOLHA O NÚMERO CORRESPONDENDE A AÇÃO:");
            System.out.println("1 - CRIAR TAREFA");
            System.out.println("2 - EXIBIR TAREFA");
            System.out.println("3 - ATUALIZAR TAREFA");
            System.out.println("4 - EXCLUIR TAREFA");
            System.out.println("5 - SAIR DO PROGRAMA");

            int numero = sc.nextInt();
            sc.nextLine();
            System.out.println(" ");

            switch (numero) {
                case 1:
                    System.out.println("ENTRE COM OS DADOS PARA CRIAR A TAREFA: ");
                    System.out.print("nm_tarefa: ");
                    String nome = sc.nextLine();
                    System.out.print("nm_status_tarefa: ");
                    String status = sc.nextLine();
                    System.out.print("nm_categoria_tarefa: ");
                    String categoria = sc.nextLine();

                    System.out.println(tarefa.insert(nome, status, categoria) + "\n");
                    break;

                case 2:
                    System.out.println("ESCOLHA O TIPO DO SELECT PARA EXIBIR A TAREFA: ");
                    System.out.println("1 - EXIBIR TODAS AS TAREFAS");
                    System.out.println("2 - EXIBIR TAREFA DE ACORDO COM O STATUS");
                    System.out.println("3 - EXIBIR TAREFA DE ACORDO COM A CATEGORIA");

                    int escolhaTipoSelect = sc.nextInt();
                    sc.nextLine();

                    switch (escolhaTipoSelect) {
                        case 1:
                            System.out.println("EXIBIR TODAS AS TAREFAS: ");
                            System.out.println(tarefa.select() + "\n");

                            break;
                        case 2:
                            System.out.println("EXIBIR TAREFA DE ACORDO COM O STATUS:");
                            System.out.print("Entre com o status para o SELECT: ");
                            String statusSelect = sc.nextLine();
                            System.out.println(tarefa.selectPorStatus(statusSelect) + "\n");
                            break;
                        case 3:
                            System.out.println("EXIBIR TAREFA DE ACORDO COM A CATEGORIA:");
                            System.out.print("Entre com a categoria para o SELECT: ");
                            String statusCategoria = sc.nextLine();
                            System.out.println(tarefa.selectPorCategoria(statusCategoria) + "\n");
                            break;
                        default:
                            System.out.println("O número escolhido é inválido! Digite um número entre 1 a 3 para escolher o tipo do select. " + "\n");
                    }
                    break;

                case 3:
                    System.out.println("ATUALIZAR TAREFA: ");
                    System.out.print("ID da tarefa que deseja atualizar: ");
                    Integer idUpdate = sc.nextInt();
                    sc.nextLine();

                    System.out.print("nm_tarefa: ");
                    String nomeUpdate = sc.nextLine();
                    System.out.print("nm_status_tarefa: ");
                    String statusUpdate = sc.nextLine();
                    System.out.print("nm_categoria_tarefa: ");
                    String categoriaUpdate = sc.nextLine();
                    System.out.println(tarefa.update(idUpdate, nomeUpdate, statusUpdate, categoriaUpdate) + "\n");

                    break;

                case 4:
                    System.out.println("EXCLUIR TAREFA: ");
                    System.out.print("Entre com o ID da tarefa para EXCLUIR: ");
                    Integer id = sc.nextInt();
                    System.out.println(tarefa.delete(id) + "\n");
                    break;

                case 5 :
                    continuar = false;
                    break;
                default:
                    System.out.println("O número escolhido é inválido! Digite um número entre 1 a 5." + "\n");
            }
        }

        System.out.println("PROGRAMA FECHADO COM SUCESSO! ");

        sc.close();
    }
}
