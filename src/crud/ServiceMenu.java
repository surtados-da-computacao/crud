package crud;

import java.sql.*;

public class ServiceMenu {
    
    private final Connection conn;
    private final Validation validator;
    
    public ServiceMenu(Validation vt, Connection connector) {
        this.validator = vt;
        this.conn = connector;
    }
    
    public void show() {
        do {
            System.out.println("----------------");
            System.out.println(" SERVICE MENU");
            System.out.println("----------------");

            System.out.println("1: List all services");
            System.out.println("2: Show one service");
            System.out.println("3: Create service");
            System.out.println("4: Update service");
            System.out.println("5: Delete service");
            System.out.println("b: back to main menu");
            System.out.println("----------------");
            String option = validator.readString("option: ");

            switch (option) {
                case "1" -> {
                    // executa a chamada do metodo listAllService()
                    listAllServices();
                }
                case "2" -> {
                    // executa a chamada do metodo showOneService()
                    showOneService();
                }
                case "3" -> {
                    // executa a chamada do metodo createService()
                    createService();
                }
                case "4" -> {
                    // executa a chamada do metodo updateService()
                    updateService();
                }
                case "5" -> {
                    // executa a chamada do metodo deleteService()
                    deleteService();
                }
                case "b" -> {
                    return;
                }
                default -> {
                    System.out.println("invalid option for service menu");
                }
            }
        } while (true);
    }

    private void listAllServices() {
        try {
            String sql = "SELECT * FROM service_details";
            // aqui estou transformando uma String em um statement que possibilita ser executada no banco de dados
            // conn eh um atributo da classe sendo acessado pelo metodo
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            // executando o stmt no banco de dados
            // o resultSet reflete a mesma quantidade de linhas que a consulta retornou do banco
            // ao executar SELECT sempre usamos executeQuery() e o retorno sempre sera do tipo ResultSet que eh o numero de linhas do banco de dados
            // precisamos percorrer o resultado em um loop para exibir
            ResultSet result = stmt.executeQuery();

            // enquanto o result.next() retornar true, existem linhas no banco de dados para serem percorridas
            while (result.next()) {
                System.out.println();
                System.out.println(result.getInt("service_id"));
                System.out.println(result.getString("service_name"));
                System.out.println(result.getDouble("service_charge"));
                System.out.println();
            }
        } catch (SQLException ex) {
            System.out.println("listAllServices error: " + ex.getMessage());
        }
    }

    private void showOneService() {
        try {
            // readInt() = metodo que faz a validacao do que o usuario digitou. so sai do loop se o usuario digitar um numero
            // chamando o metodo que valida o valor que o usuario digitou. se ele digitar algo diferente de um numero, ficara preso dentro de um loop infinito
            // o valor digitado pelo usuario sera armazenado com numero na variavel serviceId
            int serviceId = this.validator.readInt("service id: ");

            String sql = "SELECT * FROM service_details WHERE service_id = ?";
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            // na posicao 1, ou seja, na primeira aparicao do ? no sql, trocamos o valor pelo serviceId 
            // qualquer numero digitado pelo usario sera substituido onde tem a primeira interrogacao
            stmt.setInt(1, serviceId);

            // ao executar o executeQuery() o retorno sempre sera do tipo ResultSet.
            // o resultSet reflete a mesma quantidade de linhas que a consulta retornou do banco
            ResultSet result = stmt.executeQuery();
            while (result.next()) {
                System.out.println();
                System.out.println(result.getInt("service_id"));
                System.out.println(result.getString("service_name"));
                System.out.println(result.getDouble("service_charge"));
                System.out.println();
            }
        } catch (SQLException ex) {
            System.out.println("showOneService error: " + ex.getMessage());
        }
    }

    private void createService() {
        String sql = "INSERT INTO service_details (service_name, service_charge) VALUES (?, ?)";
        String serviceName = this.validator.readString("Service Name: ");
        double serviceCharge = this.validator.readDouble("Service charge: ");
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, serviceName);
            stmt.setDouble(2, serviceCharge);

            // ao executar INSERT/UPDATE/DELETE usamos executeUpdate() e este metodo sempre retorna um inteiro
            int rows = stmt.executeUpdate();
            System.out.println(rows + " rows created");
        } catch (SQLException ex) {
            System.out.println("createService error: " + ex.getMessage());
        }
    }

    private void updateService() {
        String sql = "UPDATE service_details SET service_name = ?, service_charge = ? WHERE service_id = ?";
        int serviceId = this.validator.readInt("service id: ");
        String serviceName = this.validator.readString("Service Name: ");
        double serviceCharge = this.validator.readDouble("Service charge: ");

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setDouble(2, serviceCharge);
            stmt.setString(1, serviceName);
            stmt.setInt(3, serviceId);

            // ao executar INSERT/UPDATE/DELETE usamos executeUpdate() e este metodo sempre retorna um inteiro
            int rows = stmt.executeUpdate();
            System.out.println(rows + " rows updated");
        } catch (SQLException ex) {
            System.out.println("updateService error: " + ex.getMessage());
        }
    }

    private void deleteService() {
        String sql = "DELETE FROM service_details WHERE service_id = ?";
        int serviceId = this.validator.readInt("service id: ");
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, serviceId);

            // ao executar INSERT/UPDATE/DELETE usamos executeUpdate() e este metodo sempre retorna um inteiro
            int rows = stmt.executeUpdate();
            System.out.println(rows + " rows deleted");
        } catch (SQLException ex) {
            System.out.println("deleteService error: " + ex.getMessage());
        }
    }
}
