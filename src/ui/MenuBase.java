package ui;

import service.*;
import java.util.Scanner;

public abstract class MenuBase {
    protected Scanner scanner;
    protected CursoService cursoService;
    protected UsuarioService usuarioService;
    protected TurmaService turmaService;
    protected RelatorioService relatorioService;

    public MenuBase(Scanner scanner, CursoService cursoService, UsuarioService usuarioService,
                    TurmaService turmaService, RelatorioService relatorioService) {
        this.scanner = scanner;
        this.cursoService = cursoService;
        this.usuarioService = usuarioService;
        this.turmaService = turmaService;
        this.relatorioService = relatorioService;
    }

    public abstract void exibirMenu();

    protected void limparBuffer() {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    protected int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.println("Por favor, digite um número válido.");
            scanner.next();
            System.out.print(mensagem);
        }
        int valor = scanner.nextInt();
        limparBuffer();
        return valor;
    }

    protected String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    protected double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.println("Por favor, digite um número válido.");
            scanner.next();
            System.out.print(mensagem);
        }
        double valor = scanner.nextDouble();
        limparBuffer();
        return valor;
    }
}
