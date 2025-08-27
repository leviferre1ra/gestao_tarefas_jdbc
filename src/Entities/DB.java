package Entities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    public static Connection conectar() throws SQLException {
        try{
            var jdbcUrl = "jdbc:postgresql://localhost:5432/db_tarefa";
            var user = "Levi Ferreira";
            var password = "kratoslevi1";

            return DriverManager.getConnection(jdbcUrl,user,password);

        } catch (Exception e){
            throw new SQLException();
        }
    }
}
