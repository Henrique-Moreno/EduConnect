package ui;

import service.*;
import model.*;
import java.util.Scanner;

public class MenuTurmas extends MenuBase {

    public MenuTurmas(Scanner scanner, CursoService cursoService, UsuarioService usuarioService,
                      TurmaService turmaService, RelatorioService relatorioService) {
        super(scanner, cursoService, usuarioService, turmaService, relatorioService);
    }

    @Override
    public void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n=== GERENCIAR TURMAS ===");
            System.out.println("1. Criar Turma");
            System.out.println("2. Listar Todas as Turmas");
            System.out.println("3. Buscar Turma por Código");
            System.out.println("4. Adicionar Aluno à Turma");
            System.out.println("5. Remover Aluno da Turma");
            System.out.println("6. Listar Turmas por Professor");
            System.out.println("7. Listar Turmas por Curso");
            System.out.println("8. Remover Turma");
            System.out.println("9. Gerar Relatório de Turmas");
            System.out.println("0. Voltar ao Menu Principal");

            opcao = lerInteiro("\nEscolha uma opção: ");

            switch (opcao) {
                case 1:
                    criarTurma();
                    break;
                case 2:
                    turmaService.listarTodasTurmas();
                    break;
                case 3:
                    buscarTurma();
                    break;
                case 4:
                    adicionarAlunoTurma();
                    break;
                case 5:
                    removerAlunoTurma();
                    break;
                case 6:
                    listarTurmasProfessor();
                    break;
                case 7:
                    listarTurmasCurso();
                    break;
                case 8:
                    removerTurma();
                    break;
                case 9:
                    turmaService.gerarRelatorioTurmas();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void criarTurma() {
        String codigoTurma = lerString("Código da turma: ");

        // Listar professores
        usuarioService.listarUsuariosPorTipo("PROFESSOR");
        String emailProf = lerString("Email do professor: ");
        Usuario usuarioProf = usuarioService.buscarUsuarioPorEmail(emailProf);

        if (!(usuarioProf instanceof Professor)) {
            System.out.println("Professor não encontrado!");
            return;
        }

        // Listar cursos
        cursoService.listarTodosCursos();
        String codigoCurso = lerString("Código do curso: ");
        Curso curso = cursoService.buscarCurso(codigoCurso);

        if (curso != null) {
            turmaService.criarTurma(codigoTurma, (Professor) usuarioProf, curso);
        }
    }

    private void buscarTurma() {
        String codigo = lerString("Código da turma: ");
        Turma turma = turmaService.buscarTurma(codigo);
        if (turma != null) {
            turma.mostrarResumo();
        }
    }

    private void adicionarAlunoTurma() {
        String codigoTurma = lerString("Código da turma: ");
        String emailAluno = lerString("Email do aluno: ");
        Usuario usuarioAluno = usuarioService.buscarUsuarioPorEmail(emailAluno);

        if (usuarioAluno instanceof Aluno) {
            turmaService.adicionarAlunoATurma(codigoTurma, (Aluno) usuarioAluno);
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }

    private void removerAlunoTurma() {
        String codigoTurma = lerString("Código da turma: ");
        String emailAluno = lerString("Email do aluno: ");
        Usuario usuarioAluno = usuarioService.buscarUsuarioPorEmail(emailAluno);

        if (usuarioAluno instanceof Aluno) {
            turmaService.removerAlunoDeTurma(codigoTurma, (Aluno) usuarioAluno);
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }

    private void listarTurmasProfessor() {
        String nomeProfessor = lerString("Nome do professor: ");
        turmaService.listarTurmasPorProfessor(nomeProfessor);
    }

    private void listarTurmasCurso() {
        String nomeCurso = lerString("Nome do curso: ");
        turmaService.listarTurmasPorCurso(nomeCurso);
    }

    private void removerTurma() {
        String codigo = lerString("Código da turma a remover: ");
        turmaService.removerTurma(codigo);
    }
}
