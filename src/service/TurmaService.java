package service;

import model.Turma;
import model.Professor;
import model.Curso;
import model.Aluno;
import repository.TurmaRepository;

public class TurmaService {
    private TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public void criarTurma(String codigo, Professor professor, Curso curso) {
        if (turmaRepository.buscarPorCodigo(codigo) != null) {
            System.out.println("Erro: Já existe uma turma com o código " + codigo);
            return;
        }

        Turma turma = new Turma(codigo, professor, curso);
        turmaRepository.adicionarTurma(turma);
        System.out.println("Turma " + codigo + " criada com sucesso!");
    }

    public void adicionarAlunoATurma(String codigoTurma, Aluno aluno) {
        Turma turma = turmaRepository.buscarPorCodigo(codigoTurma);
        if (turma == null) {
            System.out.println("Turma não encontrada com código: " + codigoTurma);
            return;
        }

        if (turma.getListaAlunos().contains(aluno)) {
            System.out.println("Aluno " + aluno.getNome() + " já está matriculado nesta turma.");
            return;
        }

        turma.adicionarAluno(aluno);
        System.out.println("Aluno " + aluno.getNome() + " adicionado à turma " + codigoTurma);
    }

    public void removerAlunoDeTurma(String codigoTurma, Aluno aluno) {
        Turma turma = turmaRepository.buscarPorCodigo(codigoTurma);
        if (turma == null) {
            System.out.println("Turma não encontrada com código: " + codigoTurma);
            return;
        }

        if (!turma.getListaAlunos().contains(aluno)) {
            System.out.println("Aluno " + aluno.getNome() + " não está matriculado nesta turma.");
            return;
        }

        turma.removerAluno(aluno);
        System.out.println("Aluno " + aluno.getNome() + " removido da turma " + codigoTurma);
    }

    public Turma buscarTurma(String codigo) {
        Turma turma = turmaRepository.buscarPorCodigo(codigo);
        if (turma == null) {
            System.out.println("Turma não encontrada com código: " + codigo);
        }
        return turma;
    }

    public void listarTodasTurmas() {
        System.out.println("\n=== LISTA DE TURMAS ===");
        var turmas = turmaRepository.listarTodas();

        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
        } else {
            for (int i = 0; i < turmas.size(); i++) {
                Turma turma = turmas.get(i);
                System.out.println((i + 1) + ". Código: " + turma.getCodigo() +
                        " | Curso: " + turma.getCurso().getNome() +
                        " | Professor: " + turma.getProfessor().getNome() +
                        " | Alunos: " + turma.getListaAlunos().size());
            }
            System.out.println("Total: " + turmas.size() + " turma(s)");
        }
    }

    public void listarTurmasDetalhadas() {
        System.out.println("\n=== DETALHES DE TODAS AS TURMAS ===");
        var turmas = turmaRepository.listarTodas();

        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
        } else {
            for (Turma turma : turmas) {
                turma.mostrarResumo();
                System.out.println();
            }
        }
    }

    public void listarTurmasPorProfessor(String nomeProfessor) {
        System.out.println("\n=== TURMAS DO PROFESSOR " + nomeProfessor.toUpperCase() + " ===");
        var turmas = turmaRepository.listarPorProfessor(nomeProfessor);

        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma encontrada para o professor " + nomeProfessor);
        } else {
            for (int i = 0; i < turmas.size(); i++) {
                Turma turma = turmas.get(i);
                System.out.println((i + 1) + ". Código: " + turma.getCodigo() +
                        " | Curso: " + turma.getCurso().getNome() +
                        " | Alunos: " + turma.getListaAlunos().size());
            }
        }
    }

    public void listarTurmasPorCurso(String nomeCurso) {
        System.out.println("\n=== TURMAS DO CURSO " + nomeCurso.toUpperCase() + " ===");
        var turmas = turmaRepository.listarPorCurso(nomeCurso);

        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma encontrada para o curso " + nomeCurso);
        } else {
            for (int i = 0; i < turmas.size(); i++) {
                Turma turma = turmas.get(i);
                System.out.println((i + 1) + ". Código: " + turma.getCodigo() +
                        " | Professor: " + turma.getProfessor().getNome() +
                        " | Alunos: " + turma.getListaAlunos().size());
            }
        }
    }

    public boolean removerTurma(String codigo) {
        return turmaRepository.removerTurma(codigo);
    }

    public int getQuantidadeTurmas() {
        return turmaRepository.quantidadeTurmas();
    }

    public int getTotalAlunos() {
        return turmaRepository.totalAlunos();
    }

    public void gerarRelatorioTurmas() {
        System.out.println("\n=== RELATÓRIO GERAL DE TURMAS ===");
        System.out.println("Total de turmas: " + turmaRepository.quantidadeTurmas());
        System.out.println("Total de alunos em turmas: " + turmaRepository.totalAlunos());
        listarTodasTurmas();
    }
}
