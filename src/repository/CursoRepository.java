package repository;

import model.Curso;
import java.util.ArrayList;
import java.util.List;

public class CursoRepository {
    private List<Curso> cursos;

    public CursoRepository() {
        this.cursos = new ArrayList<>();
    }

    public void adicionarCurso(Curso curso) {
        if (curso != null && !cursos.contains(curso)) {
            cursos.add(curso);
            System.out.println("Curso " + curso.getNome() + " adicionado ao repositório.");
        }
    }

    public Curso buscarPorCodigo(String codigo) {
        for (Curso curso : cursos) {
            if (curso.getCodigo().equals(codigo)) {
                return curso;
            }
        }
        return null;
    }

    public List<Curso> listarTodos() {
        return new ArrayList<>(cursos);
    }

    public boolean removerCurso(String codigo) {
        Curso curso = buscarPorCodigo(codigo);
        if (curso != null) {
            cursos.remove(curso);
            System.out.println("Curso " + curso.getNome() + " removido do repositório.");
            return true;
        }
        return false;
    }

    public int quantidadeCursos() {
        return cursos.size();
    }

    public void limparCursos() {
        cursos.clear();
        System.out.println("Todos os cursos foram removidos do repositório.");
    }
}