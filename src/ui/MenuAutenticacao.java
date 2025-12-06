package ui;

import service.*;
import model.*;
import java.util.Scanner;

public class MenuAutenticacao extends MenuBase {

    public MenuAutenticacao(Scanner scanner, CursoService cursoService, UsuarioService usuarioService,
                            TurmaService turmaService, RelatorioService relatorioService) {
        super(scanner, cursoService, usuarioService, turmaService, relatorioService);
    }

    public void exibirMenuAutenticacao() {
        System.out.println("\n=== AUTENTICAÇÃO ===");
        String login = lerString("Login (email ou código): ");
        String senha = lerString("Senha: ");

        Usuario usuario = usuarioService.autenticar(login, senha);
        if (usuario != null) {
            System.out.println("\nBem-vindo, " + usuario.getNome() + "!");
            System.out.println("Tipo de usuário: " + usuario.getTipoUsuario());

            exibirMenuUsuario(usuario);
        }
    }

    private void exibirMenuUsuario(Usuario usuario) {
        if (usuario instanceof Aluno) {
            exibirMenuAluno((Aluno) usuario);
        } else if (usuario instanceof Professor) {
            exibirMenuProfessor((Professor) usuario);
        } else if (usuario instanceof Administrador) {
            exibirMenuAdministrador((Administrador) usuario);
        }
    }

    private void exibirMenuAluno(Aluno aluno) {
        int opcao;

        do {
            System.out.println("\n=== MENU DO ALUNO ===");
            System.out.println("1. Ver minhas avaliações");
            System.out.println("2. Ver minha média");
            System.out.println("3. Gerar meu relatório");
            System.out.println("4. Ver informações do curso");
            System.out.println("0. Sair");

            opcao = lerInteiro("\nEscolha uma opção: ");

            switch (opcao) {
                case 1:
                    aluno.getAvaliacoes();
                    break;
                case 2:
                    System.out.printf("Sua média: %.2f\n", aluno.calcularMedia());
                    break;
                case 3:
                    aluno.gerarRelatorio();
                    break;
                case 4:
                    System.out.println("\nInformações do curso:");
                    System.out.println(aluno.getCurso().detalharCurso());
                    break;
                case 0:
                    System.out.println("Retornando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void exibirMenuProfessor(Professor professor) {
        int opcao;

        do {
            System.out.println("\n=== MENU DO PROFESSOR ===");
            System.out.println("1. Gerar meu relatório");
            System.out.println("2. Ver minhas turmas");
            System.out.println("3. Ver informações pessoais");
            System.out.println("0. Sair");

            opcao = lerInteiro("\nEscolha uma opção: ");

            switch (opcao) {
                case 1:
                    professor.gerarRelatorio();
                    break;
                case 2:
                    System.out.println("\nTurmas ministradas:");
                    for (int i = 0; i < professor.getTurmasMinistradas().size(); i++) {
                        Turma turma = professor.getTurmasMinistradas().get(i);
                        System.out.println((i + 1) + ". " + turma.getCodigo() +
                                " - " + turma.getCurso().getNome() +
                                " (" + turma.getListaAlunos().size() + " alunos)");
                    }
                    break;
                case 3:
                    System.out.println("\nInformações do professor:");
                    System.out.println("Nome: " + professor.getNome());
                    System.out.println("Registro: " + professor.getRegistro());
                    System.out.println("Especialidade: " + professor.getEspecialidade());
                    System.out.println("Email: " + professor.getEmail());
                    break;
                case 0:
                    System.out.println("Retornando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void exibirMenuAdministrador(Administrador admin) {
        int opcao;

        do {
            System.out.println("\n=== MENU DO ADMINISTRADOR ===");
            System.out.println("1. Gerar relatório administrativo");
            System.out.println("2. Ver estatísticas do sistema");
            System.out.println("3. Ver informações de acesso");
            System.out.println("0. Sair");

            opcao = lerInteiro("\nEscolha uma opção: ");

            switch (opcao) {
                case 1:
                    admin.gerarRelatorio();
                    break;
                case 2:
                    System.out.println("\n=== ESTATÍSTICAS DO SISTEMA ===");
                    System.out.println("Cursos: " + cursoService.getQuantidadeCursos());
                    System.out.println("Usuários: " + usuarioService.getQuantidadeUsuarios());
                    System.out.println("Turmas: " + turmaService.getQuantidadeTurmas());
                    System.out.println("Total alunos em turmas: " + turmaService.getTotalAlunos());
                    break;
                case 3:
                    System.out.println("\nInformações de acesso:");
                    System.out.println("Nome: " + admin.getNome());
                    System.out.println("Nível de acesso: " + admin.getNivelAcesso());
                    System.out.println("Email: " + admin.getEmail());
                    break;
                case 0:
                    System.out.println("Retornando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    @Override
    public void exibirMenu() {
        exibirMenuAutenticacao();
    }
}