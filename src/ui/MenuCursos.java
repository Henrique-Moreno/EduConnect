package ui;

import service.*;
import model.*;
import java.util.Scanner;

public class MenuCursos extends MenuBase {

    public MenuCursos(Scanner scanner, CursoService cursoService, UsuarioService usuarioService,
                      TurmaService turmaService, RelatorioService relatorioService) {
        super(scanner, cursoService, usuarioService, turmaService, relatorioService);
    }

    @Override
    public void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n=== GERENCIAR CURSOS ===");
            System.out.println("1. Cadastrar Curso Presencial");
            System.out.println("2. Cadastrar Curso EAD");
            System.out.println("3. Listar Todos os Cursos");
            System.out.println("4. Buscar Curso por Código");
            System.out.println("5. Remover Curso");
            System.out.println("6. Gerar Relatório de Cursos");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("\nEscolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarCursoPresencial();
                    break;
                case 2:
                    cadastrarCursoEAD();
                    break;
                case 3:
                    cursoService.listarTodosCursos();
                    break;
                case 4:
                    buscarCurso();
                    break;
                case 5:
                    removerCurso();
                    break;
                case 6:
                    cursoService.gerarRelatorioCursos();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void cadastrarCursoPresencial() {
        String nome = lerString("Nome do curso: ");
        String codigo = lerString("Código: ");
        int cargaHoraria = lerInteiro("Carga horária (horas): ");
        String sala = lerString("Sala: ");

        cursoService.cadastrarCursoPresencial(nome, codigo, cargaHoraria, sala);
    }

    private void cadastrarCursoEAD() {
        String nome = lerString("Nome do curso: ");
        String codigo = lerString("Código: ");
        int cargaHoraria = lerInteiro("Carga horária (horas): ");
        String plataforma = lerString("Plataforma: ");

        cursoService.cadastrarCursoEAD(nome, codigo, cargaHoraria, plataforma);
    }

    private void buscarCurso() {
        String codigo = lerString("Código do curso: ");
        Curso curso = cursoService.buscarCurso(codigo);
        if (curso != null) {
            System.out.println("\nCurso encontrado:");
            System.out.println(curso.detalharCurso());
        }
    }

    private void removerCurso() {
        String codigo = lerString("Código do curso a remover: ");
        cursoService.removerCurso(codigo);
    }
}
