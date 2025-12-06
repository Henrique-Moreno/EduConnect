package service;

import model.Aluno;
import model.Professor;
import model.Administrador;
import model.Curso;
import model.Usuario;
import repository.UsuarioRepository;

public class UsuarioService {
    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void cadastrarAluno(String nome, String email, String senha, String matricula, Curso curso) {
        if (usuarioRepository.buscarPorEmail(email) != null) {
            System.out.println("Erro: Já existe um usuário com o email " + email);
            return;
        }

        Aluno aluno = new Aluno(nome, email, senha, matricula, curso);
        usuarioRepository.adicionarUsuario(aluno);
        System.out.println("Aluno " + nome + " cadastrado com sucesso!");
    }

    public void cadastrarProfessor(String nome, String email, String senha, String registro, String especialidade) {
        if (usuarioRepository.buscarPorEmail(email) != null) {
            System.out.println("Erro: Já existe um usuário com o email " + email);
            return;
        }

        Professor professor = new Professor(nome, email, senha, registro, especialidade);
        usuarioRepository.adicionarUsuario(professor);
        System.out.println("Professor " + nome + " cadastrado com sucesso!");
    }

    public void cadastrarAdministrador(String nome, String email, String senha, String nivelAcesso) {
        if (usuarioRepository.buscarPorEmail(email) != null) {
            System.out.println("Erro: Já existe um usuário com o email " + email);
            return;
        }

        Administrador admin = new Administrador(nome, email, senha, nivelAcesso);
        usuarioRepository.adicionarUsuario(admin);
        System.out.println("Administrador " + nome + " cadastrado com sucesso!");
    }

    public Usuario autenticar(String login, String senha) {
        Usuario usuario = usuarioRepository.autenticarUsuario(login, senha);
        if (usuario != null) {
            System.out.println("Autenticação bem-sucedida! Bem-vindo, " + usuario.getNome());
        } else {
            System.out.println("Falha na autenticação. Login ou senha incorretos.");
        }
        return usuario;
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        Usuario usuario = usuarioRepository.buscarPorEmail(email);
        if (usuario == null) {
            System.out.println("Usuário não encontrado com email: " + email);
        }
        return usuario;
    }

    public void listarTodosUsuarios() {
        System.out.println("\n=== LISTA DE USUÁRIOS ===");
        var usuarios = usuarioRepository.listarTodos();

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            for (int i = 0; i < usuarios.size(); i++) {
                Usuario usuario = usuarios.get(i);
                System.out.println((i + 1) + ". " + usuario);
            }
            System.out.println("Total: " + usuarios.size() + " usuário(s)");
        }
    }

    public void listarUsuariosPorTipo(String tipo) {
        System.out.println("\n=== " + tipo.toUpperCase() + "S CADASTRADOS ===");
        var usuarios = usuarioRepository.listarPorTipo(tipo);

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum " + tipo.toLowerCase() + " cadastrado.");
        } else {
            for (int i = 0; i < usuarios.size(); i++) {
                Usuario usuario = usuarios.get(i);
                System.out.println((i + 1) + ". " + usuario);
            }
            System.out.println("Total: " + usuarios.size() + " " + tipo.toLowerCase() + "(s)");
        }
    }

    public boolean removerUsuario(String email) {
        return usuarioRepository.removerUsuario(email);
    }

    public int getQuantidadeUsuarios() {
        return usuarioRepository.quantidadeUsuarios();
    }

    public void gerarRelatorioUsuarios() {
        System.out.println("\n=== RELATÓRIO GERAL DE USUÁRIOS ===");
        System.out.println("Total de usuários: " + usuarioRepository.quantidadeUsuarios());

        listarUsuariosPorTipo("ALUNO");
        listarUsuariosPorTipo("PROFESSOR");
        listarUsuariosPorTipo("ADMINISTRADOR");
    }
}