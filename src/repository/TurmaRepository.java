package repository;

import model.Turma;
import java.util.ArrayList;
import java.util.List;

public class TurmaRepository {
    private List<Turma> turmas;

    public TurmaRepository() {
        this.turmas = new ArrayList<>();
    }

    public void adicionarTurma(Turma turma) {
        if (turma != null && !turmas.contains(turma)) {
            turmas.add(turma);
            System.out.println("Turma " + turma.getCodigo() + " adicionada ao repositório.");
        }
    }

    public Turma buscarPorCodigo(String codigo) {
        for (Turma turma : turmas) {
            if (turma.getCodigo().equals(codigo)) {
                return turma;
            }
        }
        return null;
    }

    public List<Turma> listarTodas() {
        return new ArrayList<>(turmas);
    }

    public List<Turma> listarPorProfessor(String nomeProfessor) {
        List<Turma> filtradas = new ArrayList<>();
        for (Turma turma : turmas) {
            if (turma.getProfessor().getNome().equalsIgnoreCase(nomeProfessor)) {
                filtradas.add(turma);
            }
        }
        return filtradas;
    }

    public List<Turma> listarPorCurso(String nomeCurso) {
        List<Turma> filtradas = new ArrayList<>();
        for (Turma turma : turmas) {
            if (turma.getCurso().getNome().equalsIgnoreCase(nomeCurso)) {
                filtradas.add(turma);
            }
        }
        return filtradas;
    }

    public boolean removerTurma(String codigo) {
        Turma turma = buscarPorCodigo(codigo);
        if (turma != null) {
            turmas.remove(turma);
            System.out.println("Turma " + turma.getCodigo() + " removida do repositório.");
            return true;
        }
        return false;
    }

    public int quantidadeTurmas() {
        return turmas.size();
    }

    public int totalAlunos() {
        int total = 0;
        for (Turma turma : turmas) {
            total += turma.getListaAlunos().size();
        }
        return total;
    }

    public void limparTurmas() {
        turmas.clear();
        System.out.println("Todas as turmas foram removidas do repositório.");
    }
}
