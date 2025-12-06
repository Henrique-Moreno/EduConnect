package ui;

import service.*;
import model.*;
import java.util.Scanner;

public class MenuUsuarios extends MenuBase {

    public MenuUsuarios(Scanner scanner, CursoService cursoService, UsuarioService usuarioService,
                        TurmaService turmaService, RelatorioService relatorioService) {
        super(scanner, cursoService, usuarioService, turmaService, relatorioService);
    }

    @Override
    public void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n=== GERENCIAR USUÁRIOS ===");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Cadastrar Professor");
            System.out.println("3. Cadastrar Administrador");
            System.out.println("4. Listar Todos os Usuários");
            System.out.println("5. Listar por Tipo");
            System.out.println("6. Buscar Usuário por Email");
            System.out.println("7. Remover Usuário");
            System.out.println("8. Gerar Relatório de Usuários");
            System.out.println("0. Voltar ao Menu Principal");

            opcao = lerInteiro("\nEscolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    cadastrarProfessor();
                    break;
                case 3:
                    cadastrarAdministrador();
                    break;
                case 4:
                    usuarioService.listarTodosUsuarios();
                    break;
                case 5:
                    listarPorTipo();
                    break;
                case 6:
                    buscarUsuario();
                    break;
                case 7:
                    removerUsuario();
                    break;
                case 8:
                    usuarioService.gerarRelatorioUsuarios();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void cadastrarAluno() {
        String nome = lerString("Nome do aluno: ");
        String email = lerString("Email: ");
        String senha = lerString("Senha: ");
        String matricula = lerString("Matrícula: ");

        // Listar cursos disponíveis
        cursoService.listarTodosCursos();
        String codigoCurso = lerString("Código do curso: ");
        Curso curso = cursoService.buscarCurso(codigoCurso);

        if (curso != null) {
            usuarioService.cadastrarAluno(nome, email, senha, matricula, curso);
        } else {
            System.out.println("Curso não encontrado!");
        }
    }

    private void cadastrarProfessor() {
        String nome = lerString("Nome do professor: ");
        String email = lerString("Email: ");
        String senha = lerString("Senha: ");
        String registro = lerString("Registro: ");
        String especialidade = lerString("Especialidade: ");

        usuarioService.cadastrarProfessor(nome, email, senha, registro, especialidade);
    }

    private void cadastrarAdministrador() {
        String nome = lerString("Nome do administrador: ");
        String email = lerString("Email: ");
        String senha = lerString("Senha: ");
        String nivelAcesso = lerString("Nível de acesso: ");

        usuarioService.cadastrarAdministrador(nome, email, senha, nivelAcesso);
    }

    private void listarPorTipo() {
        String tipo = lerString("Tipo (ALUNO, PROFESSOR, ADMINISTRADOR): ");
        usuarioService.listarUsuariosPorTipo(tipo);
    }

    private void buscarUsuario() {
        String email = lerString("Email do usuário: ");
        Usuario usuario = usuarioService.buscarUsuarioPorEmail(email);
        if (usuario != null) {
            System.out.println("\nUsuário encontrado:");
            System.out.println(usuario);
        }
    }

    private void removerUsuario() {
        String email = lerString("Email do usuário a remover: ");
        usuarioService.removerUsuario(email);
    }
}