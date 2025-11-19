import java.util.List;

public class Main {
    public static void main(String[] args) {

        AlunoRepository repoAluno = new AlunoRepository();
        CursoRepository repoCurso = new CursoRepository();
        
        // --- TESTES DE ALUNO (CRUD COMPLETO) ---
        System.out.println("\n=== TESTE DE ALUNOS (CRUD) ===");
        
        // C - CREATE
        Aluno a = new Aluno("Johnn", "Johnnzinho@teste", 99999);
        repoAluno.salvar(a); // ID 1
        Aluno b = new Aluno("Fernandinho", "FernandoLendario@amor", 0);
        repoAluno.salvar(b); // ID 2

        // U - UPDATE (ID 2)
        System.out.println("\n--- UPDATE Aluno ---");
        Aluno alunoAtualizado = new Aluno(2, "Bruno Costa Júnior", "bruno.junior@teste.com", 31);
        repoAluno.atualizar(alunoAtualizado);

        // D - DELETE (ID 1)
        System.out.println("\n--- DELETE Aluno (ID 1) ---");
        repoAluno.deletarPorId(2);
        
        // R - READ ALL (Final)
        System.out.println("\n--- Lista Final de Alunos ---");
        List<Aluno> alunos = repoAluno.listarTodos();
        for (Aluno x : alunos) {
            System.out.println(x);
        }
        
        // --- TESTES DE CURSOS (CRUD COMPLETO) ---
        System.out.println("\n=== TESTE DE CURSOS (CRUD) ===");
        
        // C - CREATE
        Curso c1 = new Curso("Desenvolvimento Web", 80);
        repoCurso.salvar(c1); // ID 1 (na tabela curso)
        Curso c2 = new Curso("Banco do amor", 1);
        repoCurso.salvar(c2); // ID 2 (na tabela curso)

        // U - UPDATE (ID 2)
        System.out.println("\n--- UPDATE Curso ---");
        Curso cursoAtualizado = new Curso(2, "Banco de Dados SQL Avançado", 60);
        repoCurso.atualizar(cursoAtualizado);

        // D - DELETE (ID 1)
        System.out.println("\n--- DELETE Curso (ID 1) ---");
        repoCurso.deletarPorId(2);
        
        // R - READ ALL (Final)
        System.out.println("\n--- Lista Final de Cursos ---");
        List<Curso> cursos = repoCurso.listarTodos();
        for (Curso c : cursos) {
            System.out.println(c);
        }
    }
}