import ui.*;
import service.*;
import repository.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("SISTEMA DE GESTÃO EDUCACIONAL - EDUCONNECT");
        System.out.println("Desenvolvido por: Lisalvo Travasso Correa");
        System.out.println("=".repeat(60));

        Scanner scanner = new Scanner(System.in);

        // Inicializar repositórios
        CursoRepository cursoRepository = new CursoRepository();
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        TurmaRepository turmaRepository = new TurmaRepository();

        // Inicializar serviços
        CursoService cursoService = new CursoService(cursoRepository);
        UsuarioService usuarioService = new UsuarioService(usuarioRepository);
        TurmaService turmaService = new TurmaService(turmaRepository);
        RelatorioService relatorioService = new RelatorioService(cursoRepository, usuarioRepository, turmaRepository);

        // Inicializar menus
        MenuPrincipal menuPrincipal = new MenuPrincipal(scanner, cursoService, usuarioService,
                turmaService, relatorioService);

        // Executar menu principal
        menuPrincipal.exibirMenu();

        scanner.close();
        System.out.println("\nSistema encerrado. Até logo!");
    }
}