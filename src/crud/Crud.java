package crud;

import java.sql.*;

public class Crud {
    
    // do lado de fora de um metodo eh atributo.
    // dentro de um metodo, eh variavel.
    // aqui estamos no escopo da classe
    
    public static void main(String[] args) {
        // aqui estou no escopo do metodo main
        Connection conn;
        
        try {
            // caso a conexao com o banco de dados falhe, o codigo vai cair no catch
            DatabaseConnector databaseConnector = new DatabaseConnector();
            conn = databaseConnector.getConnection();
        } catch (SQLException ex) {
            System.out.println("database connectin error " + ex.getMessage());
            
            // este return impede o codigo de seguir caso um erro de conexao aconteca
            return;
        }
        
        Validation vdt = new Validation();
        ServiceMenu serviceMenu = new ServiceMenu(vdt, conn);
        
        do {
            System.out.println("----------------");
            System.out.println("   MAIN MENU");
            System.out.println("----------------");

            System.out.println("1: Manage Services");
            System.out.println("2: Manage Car Type");
            System.out.println("3: Manage Bookings");
            System.out.println("x: Exit");
            System.out.println("----------------");

            String option = vdt.readString("option: ");
            
            switch (option) {
                case "1" -> {
                    serviceMenu.show();
                }
                case "2" -> {
                    System.out.println("exibir menu de car types");
                }
                case "3" -> {
                    System.out.println("exibir menu de Bookings");
                }
                case "x" -> { return; }
                default -> {
                    System.out.println("invalid option for main menu");
                }
            }
        } while (true);        
    }
}
