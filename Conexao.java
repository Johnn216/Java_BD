import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    public static Connection getConnection() {
        try {
            // Garante que o driver JDBC do MySQL seja carregado (obrigatório em versões antigas, boa prática)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Configurações do seu banco de dados
            String url = "jdbc:mysql://localhost:3306/escola";
            String usuario = "root";
            // Atenção: Mude "123456" para a sua senha real do MySQL.
            String senha = "ceub123456"; 

            return DriverManager.getConnection(url, usuario, senha);

        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Driver JDBC não encontrado.");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco de dados.");
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            System.err.println("Erro inesperado na conexão.");
            e.printStackTrace();
            return null;
        }
    }
}