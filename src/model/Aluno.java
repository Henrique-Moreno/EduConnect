package model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Usuario {
    private String matricula;
    private Curso curso;
    private List<Avaliacao> avaliacoes;
    private String loginAluno;

    public Aluno(String nome, String email, String senha, String matricula, Curso curso) {
        super(nome, email, senha);
        this.matricula = matricula;
        this.curso = curso;
        this.avaliacoes = new ArrayList<>();
        this.loginAluno = "ALN" + matricula;

        curso.matricularAluno(this);
    }

    public String getMatricula() { return matricula; }
    public Curso getCurso() { return curso; }
    public List<Avaliacao> getAvaliacoes() { return avaliacoes; }

    @Override
    public String getTipoUsuario() {
        return "ALUNO";
    }

    @Override
    public boolean autenticar(String login, String senha) {
        boolean loginCorreto = login.equals(this.loginAluno) || login.equals(this.email);
        boolean senhaCorreta = senha.equals(this.senha);
        return loginCorreto && senhaCorreta;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("\n=== RELATÓRIO DO ALUNO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Email: " + email);
        System.out.println("Curso: " + curso.getNome());
        System.out.println("Código do Curso: " + curso.getCodigo());

        System.out.println("\n=== AVALIAÇÕES ===");
        if (avaliacoes.isEmpty()) {
            System.out.println("Nenhuma avaliação registrada.");
        } else {
            double soma = 0;
            System.out.println("Avaliações realizadas:");
            for (int i = 0; i < avaliacoes.size(); i++) {
                Avaliacao av = avaliacoes.get(i);
                System.out.println((i + 1) + ". " + av.getDescricao() + ": " +
                        String.format("%.2f", av.getNota()));
                soma += av.getNota();
            }

            double media = calcularMedia();
            System.out.printf("\nMédia Final: %.2f\n", media);
            System.out.println("Situação: " + (media >= 6.0 ? "APROVADO" : "REPROVADO"));

            System.out.println("\n=== ESTATÍSTICAS ===");
            System.out.println("Total de Avaliações: " + avaliacoes.size());
            System.out.println("Maior Nota: " + String.format("%.2f", getMaiorNota()));
            System.out.println("Menor Nota: " + String.format("%.2f", getMenorNota()));
        }
    }

    @Override
    public String getTipoRelatorio() {
        return "Relatório Acadêmico Individual";
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        if (avaliacao != null) {
            avaliacoes.add(avaliacao);
        }
    }

    public double calcularMedia() {
        if (avaliacoes.isEmpty()) {
            return 0.0;
        }

        double soma = 0;
        for (Avaliacao av : avaliacoes) {
            soma += av.getNota();
        }
        return soma / avaliacoes.size();
    }

    private double getMaiorNota() {
        if (avaliacoes.isEmpty()) return 0.0;

        double maior = 0;
        for (Avaliacao av : avaliacoes) {
            if (av.getNota() > maior) {
                maior = av.getNota();
            }
        }
        return maior;
    }

    private double getMenorNota() {
        if (avaliacoes.isEmpty()) return 0.0;

        double menor = 10.0;
        for (Avaliacao av : avaliacoes) {
            if (av.getNota() < menor) {
                menor = av.getNota();
            }
        }
        return menor;
    }

    public String getDetalhes() {
        return "Aluno: " + nome + " | Matrícula: " + matricula + " | Curso: " + curso.getNome();
    }
}