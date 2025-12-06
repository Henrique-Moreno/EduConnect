package model;

import java.util.ArrayList;
import java.util.List;

public class Professor extends Usuario {
    private String registro;
    private String especialidade;
    private String loginProfessor;
    private List<Turma> turmasMinistradas;

    public Professor(String nome, String email, String senha, String registro, String especialidade) {
        super(nome, email, senha);
        this.registro = registro;
        this.especialidade = especialidade;
        this.loginProfessor = "PROF" + registro;
        this.turmasMinistradas = new ArrayList<>();
    }

    public String getRegistro() { return registro; }
    public String getEspecialidade() { return especialidade; }
    public List<Turma> getTurmasMinistradas() { return turmasMinistradas; }

    public void adicionarTurma(Turma turma) {
        if (turma != null && !turmasMinistradas.contains(turma)) {
            turmasMinistradas.add(turma);
        }
    }

    @Override
    public String getTipoUsuario() {
        return "PROFESSOR";
    }

    @Override
    public boolean autenticar(String login, String senha) {
        boolean loginCorreto = login.equals(this.loginProfessor) || login.equals(this.email);
        boolean senhaCorreta = senha.equals(this.senha);
        return loginCorreto && senhaCorreta;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("\n=== RELATÓRIO DO PROFESSOR ===");
        System.out.println("Nome: " + nome);
        System.out.println("Registro: " + registro);
        System.out.println("Especialidade: " + especialidade);
        System.out.println("Email: " + email);

        System.out.println("\n=== TURMAS MINISTRADAS ===");
        if (turmasMinistradas.isEmpty()) {
            System.out.println("Nenhuma turma ministrada.");
        } else {
            System.out.println("Total de Turmas: " + turmasMinistradas.size());

            int totalAlunos = 0;
            for (int i = 0; i < turmasMinistradas.size(); i++) {
                Turma turma = turmasMinistradas.get(i);
                System.out.println("\nTurma " + (i + 1) + ":");
                System.out.println("  Código: " + turma.getCodigo());
                System.out.println("  Curso: " + turma.getCurso().getNome());
                System.out.println("  Alunos: " + turma.getListaAlunos().size());
                totalAlunos += turma.getListaAlunos().size();
            }

            System.out.println("\n=== ESTATÍSTICAS ===");
            System.out.println("Total de Alunos: " + totalAlunos);
            double mediaAlunosPorTurma = turmasMinistradas.size() > 0 ?
                    (double) totalAlunos / turmasMinistradas.size() : 0;
            System.out.printf("Média de Alunos por Turma: %.1f\n", mediaAlunosPorTurma);
        }
    }

    @Override
    public String getTipoRelatorio() {
        return "Relatório de Atuação Docente";
    }

    public String getDetalhes() {
        return "Professor: " + nome + " | Registro: " + registro + " | Especialidade: " + especialidade;
    }
}
