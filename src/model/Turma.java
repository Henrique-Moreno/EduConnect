package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos;

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();

        professor.adicionarTurma(this);
    }

    public String getCodigo() { return codigo; }
    public Professor getProfessor() { return professor; }
    public Curso getCurso() { return curso; }
    public List<Aluno> getListaAlunos() { return listaAlunos; }

    public void adicionarAluno(Aluno aluno) {
        if (aluno != null && !listaAlunos.contains(aluno)) {
            listaAlunos.add(aluno);
        }
    }

    public void removerAluno(Aluno aluno) {
        listaAlunos.remove(aluno);
    }

    public void mostrarResumo() {
        System.out.println("\n=== RESUMO DA TURMA ===");
        System.out.println("Código: " + codigo);
        System.out.println("Professor: " + professor.getNome());
        System.out.println("Curso: " + curso.getNome());
        System.out.println("Alunos: " + listaAlunos.size());
    }
}