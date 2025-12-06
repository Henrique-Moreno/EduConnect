package service;

import model.Relatorio;
import model.Aluno;
import repository.CursoRepository;
import repository.UsuarioRepository;
import repository.TurmaRepository;
import java.util.ArrayList;
import java.util.List;

public class RelatorioService {
    private CursoRepository cursoRepository;
    private UsuarioRepository usuarioRepository;
    private TurmaRepository turmaRepository;

    public RelatorioService(CursoRepository cursoRepository,
                            UsuarioRepository usuarioRepository,
                            TurmaRepository turmaRepository) {
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
        this.turmaRepository = turmaRepository;
    }

    public void gerarRelatorioCompletoSistema() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("RELATÓRIO COMPLETO DO SISTEMA EDUCACIONAL");
        System.out.println("=".repeat(60));
        System.out.println("Data: " + java.time.LocalDate.now());
        System.out.println("Hora: " + java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")));

        System.out.println("\n=== RESUMO ESTATÍSTICO ===");
        System.out.println("Total de Cursos: " + cursoRepository.quantidadeCursos());
        System.out.println("Total de Usuários: " + usuarioRepository.quantidadeUsuarios());
        System.out.println("Total de Turmas: " + turmaRepository.quantidadeTurmas());
        System.out.println("Total de Alunos em Turmas: " + turmaRepository.totalAlunos());

        System.out.println("\n=== DISTRIBUIÇÃO DE USUÁRIOS ===");
        System.out.println("Alunos: " + usuarioRepository.listarPorTipo("ALUNO").size());
        System.out.println("Professores: " + usuarioRepository.listarPorTipo("PROFESSOR").size());
        System.out.println("Administradores: " + usuarioRepository.listarPorTipo("ADMINISTRADOR").size());

        gerarRelatoriosConsolidados();
    }

    public void gerarRelatoriosConsolidados() {
        System.out.println("\n=== RELATÓRIOS CONSOLIDADOS ===");

        // Coletar todos os objetos que implementam Relatorio
        List<Relatorio> todosRelatorios = new ArrayList<>();

        // Adicionar cursos
        todosRelatorios.addAll(cursoRepository.listarTodos());

        // Adicionar usuários
        todosRelatorios.addAll(usuarioRepository.listarTodos());

        // Gerar relatórios em sequência
        int contador = 1;
        for (Relatorio relatorio : todosRelatorios) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("RELATÓRIO " + contador + " de " + todosRelatorios.size());
            System.out.println("Tipo: " + relatorio.getTipoRelatorio());
            System.out.println("-".repeat(50));
            relatorio.gerarRelatorio();
            contador++;
        }

        System.out.println("\n=== FIM DOS RELATÓRIOS ===");
        System.out.println("Total de relatórios gerados: " + (contador - 1));
    }

    public void gerarRelatorioPersonalizado(String tipo) {
        System.out.println("\n=== RELATÓRIO PERSONALIZADO: " + tipo.toUpperCase() + " ===");

        switch (tipo.toUpperCase()) {
            case "ALUNOS":
                var alunos = usuarioRepository.listarPorTipo("ALUNO");
                if (alunos.isEmpty()) {
                    System.out.println("Nenhum aluno cadastrado.");
                } else {
                    for (int i = 0; i < alunos.size(); i++) {
                        System.out.println("\n--- Aluno " + (i + 1) + " ---");
                        alunos.get(i).gerarRelatorio();
                    }
                }
                break;

            case "PROFESSORES":
                var professores = usuarioRepository.listarPorTipo("PROFESSOR");
                if (professores.isEmpty()) {
                    System.out.println("Nenhum professor cadastrado.");
                } else {
                    for (int i = 0; i < professores.size(); i++) {
                        System.out.println("\n--- Professor " + (i + 1) + " ---");
                        professores.get(i).gerarRelatorio();
                    }
                }
                break;

            case "CURSOS":
                var cursos = cursoRepository.listarTodos();
                if (cursos.isEmpty()) {
                    System.out.println("Nenhum curso cadastrado.");
                } else {
                    for (int i = 0; i < cursos.size(); i++) {
                        System.out.println("\n--- Curso " + (i + 1) + " ---");
                        cursos.get(i).gerarRelatorio();
                    }
                }
                break;

            case "TURMAS":
                var turmas = turmaRepository.listarTodas();
                if (turmas.isEmpty()) {
                    System.out.println("Nenhuma turma cadastrada.");
                } else {
                    for (int i = 0; i < turmas.size(); i++) {
                        System.out.println("\n--- Turma " + (i + 1) + " ---");
                        turmas.get(i).mostrarResumo();
                    }
                }
                break;

            default:
                System.out.println("Tipo de relatório inválido. Opções: ALUNOS, PROFESSORES, CURSOS, TURMAS");
        }
    }

    public void gerarEstatisticasAvancadas() {
        System.out.println("\n=== ESTATÍSTICAS AVANÇADAS ===");

        // Cálculo de médias
        var alunos = usuarioRepository.listarPorTipo("ALUNO");
        double somaMedias = 0;
        int alunosComNotas = 0;

        for (var usuario : alunos) {
            if (usuario instanceof Aluno) {
                Aluno aluno = (Aluno) usuario;
                double media = aluno.calcularMedia();
                if (media > 0) {
                    somaMedias += media;
                    alunosComNotas++;
                }
            }
        }

        double mediaGeral = alunosComNotas > 0 ? somaMedias / alunosComNotas : 0;

        System.out.printf("Média Geral dos Alunos: %.2f\n", mediaGeral);
        System.out.println("Alunos com avaliações: " + alunosComNotas + " de " + alunos.size());
        System.out.println("Taxa de aprovação: " + calcularTaxaAprovacao() + "%");

        // Turmas mais cheias
        System.out.println("\n=== TURMAS COM MAIS ALUNOS ===");
        var turmas = turmaRepository.listarTodas();
        if (!turmas.isEmpty()) {
            turmas.sort((t1, t2) -> Integer.compare(t2.getListaAlunos().size(), t1.getListaAlunos().size()));

            for (int i = 0; i < Math.min(3, turmas.size()); i++) {
                var turma = turmas.get(i);
                System.out.println((i + 1) + ". " + turma.getCodigo() +
                        " - " + turma.getListaAlunos().size() + " alunos");
            }
        }
    }

    private double calcularTaxaAprovacao() {
        var alunos = usuarioRepository.listarPorTipo("ALUNO");
        int aprovados = 0;
        int totalComMedia = 0;

        for (var usuario : alunos) {
            if (usuario instanceof Aluno) {
                Aluno aluno = (Aluno) usuario;
                double media = aluno.calcularMedia();
                if (media > 0) {
                    totalComMedia++;
                    if (media >= 6.0) {
                        aprovados++;
                    }
                }
            }
        }

        return totalComMedia > 0 ? (aprovados * 100.0) / totalComMedia : 0;
    }
}
