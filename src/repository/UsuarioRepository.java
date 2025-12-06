package repository;

import model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private List<Usuario> usuarios;

    public UsuarioRepository() {
        this.usuarios = new ArrayList<>();
    }

    public void adicionarUsuario(Usuario usuario) {
        if (usuario != null && !usuarios.contains(usuario)) {
            usuarios.add(usuario);
            System.out.println("Usuário " + usuario.getNome() + " adicionado ao repositório.");
        }
    }

    public Usuario buscarPorEmail(String email) {
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equals(email)) {
                return usuario;
            }
        }
        return null;
    }

    public Usuario autenticarUsuario(String login, String senha) {
        for (Usuario usuario : usuarios) {
            if (usuario.autenticar(login, senha)) {
                return usuario;
            }
        }
        return null;
    }

    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios);
    }

    public List<Usuario> listarPorTipo(String tipo) {
        List<Usuario> filtrados = new ArrayList<>();
        for (Usuario usuario : usuarios) {
            if (usuario.getTipoUsuario().equalsIgnoreCase(tipo)) {
                filtrados.add(usuario);
            }
        }
        return filtrados;
    }

    public boolean removerUsuario(String email) {
        Usuario usuario = buscarPorEmail(email);
        if (usuario != null) {
            usuarios.remove(usuario);
            System.out.println("Usuário " + usuario.getNome() + " removido do repositório.");
            return true;
        }
        return false;
    }

    public int quantidadeUsuarios() {
        return usuarios.size();
    }

    public void limparUsuarios() {
        usuarios.clear();
        System.out.println("Todos os usuários foram removidos do repositório.");
    }
}