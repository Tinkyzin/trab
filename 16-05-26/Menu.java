package cadastro.ui;

import cadastro.dao.ClienteDAO;
import cadastro.model.Cliente;
import java.util.List;
import java.util.Scanner;

/**
 * Menu principal do sistema de cadastro de clientes.
 * Interface via terminal (console).
 */
public class Menu {

    private static final Scanner   scanner = new Scanner(System.in);
    private static final ClienteDAO dao    = new ClienteDAO();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║   SISTEMA DE CADASTRO        ║");
            System.out.println("╠══════════════════════════════╣");
            System.out.println("║  1. Cadastrar cliente        ║");
            System.out.println("║  2. Listar clientes          ║");
            System.out.println("║  3. Buscar por ID            ║");
            System.out.println("║  4. Atualizar cliente        ║");
            System.out.println("║  5. Excluir cliente          ║");
            System.out.println("║  0. Sair                     ║");
            System.out.println("╚══════════════════════════════╝");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(scanner.nextLine().trim());

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> atualizar();
                case 5 -> excluir();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ---- Cadastrar ----
    static void cadastrar() {
        System.out.println("\n--- Novo Cliente ---");
        Cliente c = new Cliente();
        System.out.print("Nome:     "); c.setNome    (scanner.nextLine());
        System.out.print("Email:    "); c.setEmail   (scanner.nextLine());
        System.out.print("Telefone: "); c.setTelefone(scanner.nextLine());
        System.out.print("CPF:      "); c.setCpf     (scanner.nextLine());
        System.out.print("Endereço: "); c.setEndereco(scanner.nextLine());
        System.out.print("Cidade:   "); c.setCidade  (scanner.nextLine());
        System.out.print("UF:       "); c.setUf      (scanner.nextLine());

        System.out.println(dao.inserir(c)
            ? "✔ Cliente cadastrado! ID: " + c.getId()
            : "✘ Erro ao cadastrar.");
    }

    // ---- Listar ----
    static void listar() {
        List<Cliente> lista = dao.listarTodos();
        if (lista.isEmpty()) { System.out.println("Nenhum cliente cadastrado."); return; }
        System.out.println("\n--- Clientes ---");
        lista.forEach(System.out::println);
    }

    // ---- Buscar ----
    static void buscar() {
        System.out.print("ID: ");
        Cliente c = dao.buscarPorId(Integer.parseInt(scanner.nextLine().trim()));
        System.out.println(c != null ? c : "Cliente não encontrado.");
    }

    // ---- Atualizar ----
    static void atualizar() {
        System.out.print("ID do cliente a atualizar: ");
        Cliente c = dao.buscarPorId(Integer.parseInt(scanner.nextLine().trim()));
        if (c == null) { System.out.println("Não encontrado."); return; }

        System.out.print("Novo nome     [" + c.getNome()     + "]: ");
        String v = scanner.nextLine(); if (!v.isBlank()) c.setNome(v);
        System.out.print("Novo email    [" + c.getEmail()    + "]: ");
        v = scanner.nextLine(); if (!v.isBlank()) c.setEmail(v);
        System.out.print("Novo telefone [" + c.getTelefone() + "]: ");
        v = scanner.nextLine(); if (!v.isBlank()) c.setTelefone(v);
        System.out.print("Novo endereço [" + c.getEndereco() + "]: ");
        v = scanner.nextLine(); if (!v.isBlank()) c.setEndereco(v);
        System.out.print("Nova cidade   [" + c.getCidade()   + "]: ");
        v = scanner.nextLine(); if (!v.isBlank()) c.setCidade(v);
        System.out.print("Nova UF       [" + c.getUf()       + "]: ");
        v = scanner.nextLine(); if (!v.isBlank()) c.setUf(v);

        System.out.println(dao.atualizar(c) ? "✔ Atualizado!" : "✘ Erro.");
    }

    // ---- Excluir ----
    static void excluir() {
        System.out.print("ID a excluir: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Confirmar exclusão? (s/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("s"))
            System.out.println(dao.excluir(id) ? "✔ Excluído!" : "✘ Erro.");
    }
}
