package model;

public class CursoEAD extends Curso {
    private String plataforma;

    public CursoEAD(String nome, String codigo, int cargaHoraria, String plataforma) {
        super(nome, codigo, cargaHoraria);
        this.plataforma = plataforma;
    }

    public String getPlataforma() { return plataforma; }

    @Override
    public String detalharCurso() {
        return "CURSO EAD: " + getNome() +
                " | Código: " + getCodigo() +
                " | Carga Horária: " + getCargaHoraria() + "h" +
                " | Plataforma: " + plataforma;
    }

    @Override
    public void gerarRelatorio() {
        super.gerarRelatorio();
        System.out.println("Modalidade: Educação a Distância (EAD)");
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Tipo: Curso 100% online");
    }
}
