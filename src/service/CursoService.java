package service;

import model.Curso;
import model.CursoEAD;
import model.CursoPresencial;
import repository.CursoRepository;

public class CursoService {
    private CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public void cadastrarCursoPresencial(String nome, String codigo, int cargaHoraria, String sala) {
        if (cursoRepository.buscarPorCodigo(codigo) != null) {
            System.out.println("Erro: Já existe um curso com o código " + codigo);
            return;
        }

        CursoPresencial curso = new CursoPresencial(nome, codigo, cargaHoraria, sala);
        cursoRepository.adicionarCurso(curso);
        System.out.println("Curso presencial cadastrado com sucesso!");
    }

    public void cadastrarCursoEAD(String nome, String codigo, int cargaHoraria, String plataforma) {
        if (cursoRepository.buscarPorCodigo(codigo) != null) {
            System.out.println("Erro: Já existe um curso com o código " + codigo);
            return;
        }

        CursoEAD curso = new CursoEAD(nome, codigo, cargaHoraria, plataforma);
        cursoRepository.adicionarCurso(curso);
        System.out.println("Curso EAD cadastrado com sucesso!");
    }

    public Curso buscarCurso(String codigo) {
        Curso curso = cursoRepository.buscarPorCodigo(codigo);
        if (curso == null) {
            System.out.println("Curso não encontrado com código: " + codigo);
        }
        return curso;
    }

    public void listarTodosCursos() {
        System.out.println("\n=== LISTA DE CURSOS ===");
        var cursos = cursoRepository.listarTodos();

        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
        } else {
            for (int i = 0; i < cursos.size(); i++) {
                Curso curso = cursos.get(i);
                System.out.println((i + 1) + ". " + curso.detalharCurso());
            }
            System.out.println("Total: " + cursos.size() + " curso(s)");
        }
    }

    public void listarCursosDetalhados() {
        System.out.println("\n=== DETALHES DE TODOS OS CURSOS ===");
        var cursos = cursoRepository.listarTodos();

        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
        } else {
            for (Curso curso : cursos) {
                curso.gerarRelatorio();
                System.out.println();
            }
        }
    }

    public boolean removerCurso(String codigo) {
        return cursoRepository.removerCurso(codigo);
    }

    public int getQuantidadeCursos() {
        return cursoRepository.quantidadeCursos();
    }

    public void gerarRelatorioCursos() {
        System.out.println("\n=== RELATÓRIO GERAL DE CURSOS ===");
        System.out.println("Total de cursos: " + cursoRepository.quantidadeCursos());
        listarTodosCursos();
    }
}
