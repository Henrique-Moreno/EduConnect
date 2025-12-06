package ui;

import service.*;
import java.util.Scanner;

public class MenuPrincipal extends MenuBase {
    private MenuCursos menuCursos;
    private MenuUsuarios menuUsuarios;
    private MenuTurmas menuTurmas;
    private MenuRelatorios menuRelatorios;
    private MenuAutenticacao menuAutenticacao;

    public MenuPrincipal(Scanner scanner, CursoService cursoService, UsuarioService usuarioService,
                         TurmaService turmaService, RelatorioService relatorioService) {
        super(scanner, cursoService, usuarioService, turmaService, relatorioService);

        // Inicializar sub-menus
        this.menuCursos = new MenuCursos(scanner, cursoService, usuarioService, turmaService, relatorioService);
        this.menuUsuarios = new MenuUsuarios(scanner, cursoService, usuarioService, turmaService, relatorioService);
        this.menuTurmas = new MenuTurmas(scanner, cursoService, usuarioService, turmaService, relatorioService);
        this.menuRelatorios = new MenuRelatorios(scanner, cursoService, usuarioService, turmaService, relatorioService);
        this.menuAutenticacao = new MenuAutenticacao(scanner, cursoService, usuarioService, turmaService, relatorioService);
    }

    @Override
    public void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("SISTEMA DE GESTÃO EDUCACIONAL - EDUCONNECT");
            System.out.println("=".repeat(60));
            System.out.println("1. Gerenciar Cursos");
            System.out.println("2. Gerenciar Usuários");
            System.out.println("3. Gerenciar Turmas");
            System.out.println("4. Gerar Relatórios");
            System.out.println("5. Autenticação");
            System.out.println("6. Estatísticas do Sistema");
            System.out.println("7. Dados de Exemplo");
            System.out.println("0. Sair");

            opcao = lerInteiro("\nEscolha uma opção: ");

            switch (opcao) {
                case 1:
                    menuCursos.exibirMenu();
                    break;
                case 2:
                    menuUsuarios.exibirMenu();
                    break;
                case 3:
                    menuTurmas.exibirMenu();
                    break;
                case 4:
                    menuRelatorios.exibirMenu();
                    break;
                case 5:
                    menuAutenticacao.exibirMenu();
                    break;
                case 6:
                    exibirEstatisticas();
                    break;
                case 7:
                    exibirDadosExemplo();
                    break;
                case 0:
                    System.out.println("\nEncerrando sistema... Obrigado!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);
    }

    private void exibirEstatisticas() {
        System.out.println("\n=== ESTATÍSTICAS DO SISTEMA ===");
        System.out.println("Cursos cadastrados: " + cursoService.getQuantidadeCursos());
        System.out.println("Usuários cadastrados: " + usuarioService.getQuantidadeUsuarios());
        System.out.println("Turmas cadastradas: " + turmaService.getQuantidadeTurmas());
        System.out.println("Total de alunos em turmas: " + turmaService.getTotalAlunos());

        relatorioService.gerarEstatisticasAvancadas();
    }

    private void exibirDadosExemplo() {
        System.out.println("\n=== DADOS DE EXEMPLO DISPONÍVEIS ===");
        System.out.println("O sistema já possui dados de exemplo pré-cadastrados:");
        System.out.println("- 2 cursos (1 presencial, 1 EAD)");
        System.out.println("- 3 alunos (Lisalvo Travasso Correa, Maria Santos, João Oliveira)");
        System.out.println("- 1 professor (Dr. Silva)");
        System.out.println("- 1 administrador (Admin Sistema)");
        System.out.println("\nUse as opções do menu para visualizar ou adicionar mais dados.");
    }
}