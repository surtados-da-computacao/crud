package crud;

import java.sql.*;

public class DatabaseConnector {
    String url = "jdbc:mysql://localhost:3306/";
    String database = "crud_example";
    String username = "root";
    String password = "";
    
    private Connection conn;
    
    public DatabaseConnector() throws SQLException {
        // inicializa a conexao com o banco de dados
        // lanca uma exception do tipo SQLException caso a conexao falhe. o Crud.java vai capturar no catch
       conn = DriverManager.getConnection(url + database, username, password);
    }
    
    public Connection getConnection() {
        return conn;
    }
}
