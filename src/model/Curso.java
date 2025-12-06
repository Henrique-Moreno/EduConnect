package model;

import java.util.ArrayList;
import java.util.List;

public class Curso implements Relatorio {
    private String nome;
    private String codigo;
    private int cargaHoraria;
    private List<Aluno> alunosMatriculados;

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
        this.alunosMatriculados = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }
    public int getCargaHoraria() { return cargaHoraria; }
    public List<Aluno> getAlunosMatriculados() { return alunosMatriculados; }

    public void matricularAluno(Aluno aluno) {
        if (aluno != null && !alunosMatriculados.contains(aluno)) {
            alunosMatriculados.add(aluno);
        }
    }

    public String detalharCurso() {
        return "Curso: " + nome + " | Código: " + codigo + " | Carga Horária: " + cargaHoraria + "h";
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("\n=== RELATÓRIO DO CURSO ===");
        System.out.println("Curso: " + nome);
        System.out.println("Código: " + codigo);
        System.out.println("Carga Horária: " + cargaHoraria + " horas");
        System.out.println("Total de Alunos Matriculados: " + alunosMatriculados.size());

        if (!alunosMatriculados.isEmpty()) {
            System.out.println("\nAlunos Matriculados:");
            for (int i = 0; i < alunosMatriculados.size(); i++) {
                System.out.println((i + 1) + ". " + alunosMatriculados.get(i).getNome());
            }

            double mediaTurma = calcularMediaTurma();
            System.out.printf("\nMédia da Turma: %.2f\n", mediaTurma);
            System.out.println("Aluno com Maior Média: " + getAlunoMaiorMedia());
        }
    }

    @Override
    public String getTipoRelatorio() {
        return "Relatório Acadêmico do Curso";
    }

    private double calcularMediaTurma() {
        if (alunosMatriculados.isEmpty()) return 0.0;

        double soma = 0;
        int contador = 0;

        for (Aluno aluno : alunosMatriculados) {
            double mediaAluno = aluno.calcularMedia();
            if (mediaAluno > 0) {
                soma += mediaAluno;
                contador++;
            }
        }

        return contador > 0 ? soma / contador : 0.0;
    }

    private String getAlunoMaiorMedia() {
        if (alunosMatriculados.isEmpty()) return "Nenhum";

        Aluno melhorAluno = null;
        double maiorMedia = 0;

        for (Aluno aluno : alunosMatriculados) {
            double media = aluno.calcularMedia();
            if (media > maiorMedia) {
                maiorMedia = media;
                melhorAluno = aluno;
            }
        }

        return melhorAluno != null ?
                melhorAluno.getNome() + " (Média: " + String.format("%.2f", maiorMedia) + ")" :
                "Nenhum";
    }

    @Override
    public String toString() {
        return detalharCurso();
    }
}
