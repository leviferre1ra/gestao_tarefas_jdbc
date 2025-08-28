package Entities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    public static Connection conectar() throws SQLException {
        try{
            var jdbcUrl = "jdbc:postgresql://localhost:5432/db_tarefa";
            var user = "postgres";
            var password = "";

            return DriverManager.getConnection(jdbcUrl,user,password);

        } catch (SQLException e){
            System.err.println(e.getMessage());
            return null;
        }
    }
}
