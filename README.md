# Gestão de Tarefas com Persistência JDBC (Console)

## 📌 Descrição  
Este é um sistema de **gestão de tarefas** desenvolvido em **Java** com **JDBC** e integração ao banco de dados **PostgreSQL**.  
O programa permite que os usuários criem, editem, excluam e marquem tarefas como concluídas. Além disso, as tarefas podem ser **categorizadas** e exibidas de acordo com **status** ou **categoria**.  

Foi desenvolvido como um projeto de estudo para praticar conceitos de:
- Programação em Java (orientação a objetos, coleções e tratamento de exceções).  
- JDBC (Java Database Connectivity).  
- Integração com banco de dados relacional (PostgreSQL).  
- Estruturação em camadas (Entities, Controller, Application).  

---

## ⚙️ Funcionalidades
- Criar tarefa  
- Listar todas as tarefas  
- Filtrar tarefas por **status**  
- Filtrar tarefas por **categoria**  
- Atualizar dados de uma tarefa  
- Excluir tarefa  

---

## 🚀 Desafios Extras
- Implementar filtros por **status** e **categoria** (já implementados)  
- Possibilitar marcação de tarefas como **concluídas**  
- Expandir para interface gráfica ou API REST futuramente  

---

## 🗄️ Estrutura do Projeto
src/

├── Application/

│ └── Main.java # Classe principal com menu de interação (console)

├── Controller/

│ └── TarefaController.java # Contém a lógica de CRUD com JDBC

├── Entities/

│ ├── Tarefa.java # Entidade que representa a tarefa

│ └── DB.java # Classe utilitária para conexão com PostgreSQL




## 🛢️ Banco de Dados
O projeto utiliza **PostgreSQL**.  
Exemplo de criação da tabela utilizada:  

```sql
CREATE DATABASE db_tarefa;

CREATE TABLE tb_tarefa (
    id_tarefa SERIAL PRIMARY KEY,
    nm_tarefa VARCHAR(100) NOT NULL,
    nm_status_tarefa VARCHAR(50) NOT NULL,
    nm_categoria_tarefa VARCHAR(50) NOT NULL
);
```

## ▶️ Como Executar

Clonar este repositório:

git clone https://github.com/seu-usuario/seu-repositorio.git
Abrir o projeto em uma IDE (IntelliJ, Eclipse, VS Code).

Configurar o banco de dados no arquivo DB.java:

var jdbcUrl = "jdbc:postgresql://localhost:5432/db_tarefa";
var user = "postgres";
var password = "sua_senha";


Executar a classe Main.java.

Interagir com o menu do console.

📖 Exemplo de Uso
```ESCOLHA O NÚMERO CORRESPONDENDE A AÇÃO:
1 - CRIAR TAREFA
2 - EXIBIR TAREFA
3 - ATUALIZAR TAREFA
4 - EXCLUIR TAREFA
5 - SAIR DO PROGRAMA
```
## 🛠️ Tecnologias Utilizadas

Java 21+

JDBC

PostgreSQL

✨ Autor
Projeto de estudo desenvolvido por Levi Ferreira, com foco em praticar Java, JDBC e integração com banco de dados.

