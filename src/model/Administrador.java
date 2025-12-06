package model;

public class Administrador extends Usuario {
    private String nivelAcesso;
    private String loginAdmin;

    public Administrador(String nome, String email, String senha, String nivelAcesso) {
        super(nome, email, senha);
        this.nivelAcesso = nivelAcesso;
        this.loginAdmin = "ADMIN" + email.split("@")[0];
    }

    public String getNivelAcesso() { return nivelAcesso; }

    @Override
    public String getTipoUsuario() {
        return "ADMINISTRADOR";
    }

    @Override
    public boolean autenticar(String login, String senha) {
        boolean loginCorreto = login.equals(this.loginAdmin) || login.equals(this.email);
        boolean senhaCorreta = senha.equals(this.senha);
        return loginCorreto && senhaCorreta;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("\n=== RELATÓRIO ADMINISTRATIVO ===");
        System.out.println("Administrador: " + nome);
        System.out.println("Nível de Acesso: " + nivelAcesso);
        System.out.println("Email: " + email);
        System.out.println("Data do Relatório: " + java.time.LocalDate.now());
        System.out.println("Hora: " + java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")));

        System.out.println("\n=== AÇÕES DISPONÍVEIS ===");
        System.out.println("1. Gerenciar usuários");
        System.out.println("2. Gerar relatórios do sistema");
        System.out.println("3. Configurar parâmetros");
        System.out.println("4. Auditoria de acesso");
    }

    @Override
    public String getTipoRelatorio() {
        return "Relatório Administrativo do Sistema";
    }

    public String getDetalhes() {
        return "Administrador: " + nome + " | Nível: " + nivelAcesso + " | Email: " + email;
    }
}