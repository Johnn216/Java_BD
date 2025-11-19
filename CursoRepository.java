import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CursoRepository {

    public void salvar(Curso curso) {
        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "INSERT INTO curso (nome, carga_horaria) VALUES ('"
                    + curso.getNome() + "', " + curso.getCargaHoraria() + ")";

            stmt.executeUpdate(sql);
            System.out.println("Curso '" + curso.getNome() + "' salvo com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Curso> listarTodos() {
        List<Curso> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "SELECT id, nome, carga_horaria FROM curso";
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                int cargaHoraria = rs.getInt("carga_horaria");

                lista.add(new Curso(id, nome, cargaHoraria));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // U - UPDATE (Atualizar Curso)
    public void atualizar(Curso curso) {
        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "UPDATE curso SET nome = '" 
                    + curso.getNome() + "', carga_horaria = " 
                    + curso.getCargaHoraria() + " WHERE id = " 
                    + curso.getId();

            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("Curso com ID " + curso.getId() + " atualizado com sucesso!");
            } else {
                System.out.println("Curso com ID " + curso.getId() + " não encontrado para atualização.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // D - DELETE (Deletar por ID)
    public void deletarPorId(int id) {
        try (Connection conn = Conexao.getConnection(); 
             Statement stmt = conn.createStatement()) {

            String sql = "DELETE FROM curso WHERE id = " + id;
            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("Curso com ID " + id + " excluído com sucesso!");
            } else {
                System.out.println("Curso com ID " + id + " não encontrado para exclusão.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}