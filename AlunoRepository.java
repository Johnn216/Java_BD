import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepository {

    // C - CREATE (Inserir)
    public void salvar(Aluno aluno) {
        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "INSERT INTO aluno (nome, email, idade) VALUES ('"
                    + aluno.getNome() + "', '" + aluno.getEmail() + "', "
                    + aluno.getIdade() + ")";

            stmt.executeUpdate(sql);
            System.out.println("Aluno '" + aluno.getNome() + "' salvo com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // U - UPDATE (Atualizar)
    public void atualizar(Aluno aluno) {
        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "UPDATE aluno SET nome = '" 
                    + aluno.getNome() + "', email = '" 
                    + aluno.getEmail() + "', idade = " 
                    + aluno.getIdade() + " WHERE id = " 
                    + aluno.getId();

            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("Aluno com ID " + aluno.getId() + " atualizado com sucesso!");
            } else {
                System.out.println("Aluno com ID " + aluno.getId() + " não encontrado para atualização.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // R - READ (Listar Todos)
    public List<Aluno> listarTodos() {
        List<Aluno> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "SELECT id, nome, email, idade FROM aluno";
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                int idade = rs.getInt("idade");

                lista.add(new Aluno(id, nome, email, idade));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // R - READ (Buscar por ID)
    public Aluno buscarPorId(int id) {
        Aluno aluno = null;

        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "SELECT id, nome, email, idade FROM aluno WHERE id = " + id;
            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                int idade = rs.getInt("idade");
                aluno = new Aluno(id, nome, email, idade);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return aluno;
    }

    // D - DELETE (Deletar por ID)
    public void deletarPorId(int id) {
        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "DELETE FROM aluno WHERE id = " + id;
            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("Aluno com ID " + id + " excluído com sucesso!");
            } else {
                System.out.println("Aluno com ID " + id + " não encontrado para exclusão.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}