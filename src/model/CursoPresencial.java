package model;

public class CursoPresencial extends Curso {
    private String sala;

    public CursoPresencial(String nome, String codigo, int cargaHoraria, String sala) {
        super(nome, codigo, cargaHoraria);
        this.sala = sala;
    }

    public String getSala() { return sala; }

    @Override
    public String detalharCurso() {
        return "CURSO PRESENCIAL: " + getNome() +
                " | Código: " + getCodigo() +
                " | Carga Horária: " + getCargaHoraria() + "h" +
                " | Sala: " + sala;
    }

    @Override
    public void gerarRelatorio() {
        super.gerarRelatorio();
        System.out.println("Modalidade: Presencial");
        System.out.println("Sala de Aula: " + sala);
        System.out.println("Tipo: Curso com aulas presenciais");
    }
}