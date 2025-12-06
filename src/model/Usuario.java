package model;

public abstract class Usuario implements Autenticacao, Relatorio {
    protected String nome;
    protected String email;
    protected String senha;

    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }

    public abstract String getTipoUsuario();

    @Override
    public String toString() {
        return getTipoUsuario() + ": " + nome + " | Email: " + email;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("\n=== RELATÓRIO BÁSICO ===");
        System.out.println("Tipo: " + getTipoRelatorio());
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
    }

    @Override
    public String getTipoRelatorio() {
        return "Relatório de " + getTipoUsuario();
    }
}