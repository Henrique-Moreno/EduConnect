package ui;

import service.*;
import java.util.Scanner;

public class MenuRelatorios extends MenuBase {

    public MenuRelatorios(Scanner scanner, CursoService cursoService, UsuarioService usuarioService,
                          TurmaService turmaService, RelatorioService relatorioService) {
        super(scanner, cursoService, usuarioService, turmaService, relatorioService);
    }

    @Override
    public void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n=== GERAR RELATÓRIOS ===");
            System.out.println("1. Relatório Completo do Sistema");
            System.out.println("2. Relatórios Consolidados (todos)");
            System.out.println("3. Relatório Personalizado");
            System.out.println("4. Relatório de Alunos");
            System.out.println("5. Relatório de Professores");
            System.out.println("6. Relatório de Cursos");
            System.out.println("7. Relatório de Turmas");
            System.out.println("0. Voltar ao Menu Principal");

            opcao = lerInteiro("\nEscolha uma opção: ");

            switch (opcao) {
                case 1:
                    relatorioService.gerarRelatorioCompletoSistema();
                    break;
                case 2:
                    relatorioService.gerarRelatoriosConsolidados();
                    break;
                case 3:
                    gerarRelatorioPersonalizado();
                    break;
                case 4:
                    relatorioService.gerarRelatorioPersonalizado("ALUNOS");
                    break;
                case 5:
                    relatorioService.gerarRelatorioPersonalizado("PROFESSORES");
                    break;
                case 6:
                    relatorioService.gerarRelatorioPersonalizado("CURSOS");
                    break;
                case 7:
                    relatorioService.gerarRelatorioPersonalizado("TURMAS");
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void gerarRelatorioPersonalizado() {
        String tipo = lerString("Tipo de relatório: ALUNOS, PROFESSORES, CURSOS, TURMAS: ");
        relatorioService.gerarRelatorioPersonalizado(tipo);
    }
}
