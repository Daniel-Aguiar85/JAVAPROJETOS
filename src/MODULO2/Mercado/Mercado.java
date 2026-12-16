package MODULO2.Mercado;

import java.util.*;

public class Mercado {
    static Scanner sc = new Scanner(System.in);

    // CORREÇÃO: "Produtos" com P maiúsculo para bater com o nome da classe
    static ArrayList<Produtos> listaProdutos = new ArrayList<>();
    static Map<Produtos, Integer> carrinho = new HashMap<>();

    public static void main(String[] args) {
        Mercado.Menu();
    }

    public static void Menu() {
        System.out.println("=================================");
        System.out.println("========= Bem Vindo(a) ==========");
        System.out.println("========= Avança Shop  ==========");
        System.out.println("=================================");

        System.out.println("\nSelecione uma Opção abaixo:");
        System.out.println("1 - Cadastrar um Produto");
        System.out.println("2 - Listar Produtos");
        System.out.println("3 - Comprar Produtos");
        System.out.println("4 - Visualizar o Carrinho");
        System.out.println("5 - Sair do Sistema");

        int opcao = 0;
        try {
            opcao = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida! Digite um número.");
            Utilitarios.pausar(1);
            Menu();
            return;
        }

        switch (opcao) {
            case 1:
                cadastrarProduto();
                break;
            case 2:
                listarProduto();
                break;
            case 3:
                comprarProduto();
                break;
            case 4:
                visualizarCarrinho();
                break;
            case 5:
                System.out.println("Volte Sempre!");
                System.exit(0);
                break;
            default:
                System.out.println("Opção Inválida");
                Utilitarios.pausar(2);
                Menu();
                break;
        }
    }

    public static void cadastrarProduto() {
        System.out.println("Cadastrando Produto...");
        System.out.print("Informe o Nome do Produto: ");
        String nome = sc.nextLine();

        System.out.print("Informe o Preço do Produto: ");
        try {
            double preco = Double.parseDouble(sc.nextLine());
            Produtos produto = new Produtos(nome, preco);
            listaProdutos.add(produto);
            System.out.println("O produto " + produto.getNome() + " foi cadastrado com Sucesso!");
        } catch (NumberFormatException e) {
            System.out.println("Preço inválido! Use o formato 0.00");
        }

        Utilitarios.pausar(2);
        Menu();
    }

    public static void listarProduto() {
        if (!listaProdutos.isEmpty()) {
            System.out.println("--- Listagem de Produtos ---");
            for (Produtos p : listaProdutos) {
                System.out.println(p);
            }
        } else {
            System.out.println("Ainda não temos nenhum produto cadastrado.");
        }
        Utilitarios.pausar(2);
        Menu();
    }

    public static void comprarProduto() {
        if (!listaProdutos.isEmpty()) {
            System.out.println("============= Produtos Disponíveis ==============");
            for (Produtos p : listaProdutos) {
                System.out.println(p);
                System.out.println("---------------------------");
            }

            System.out.print("Informe o Código do Produto: ");
            try {
                int codigo = Integer.parseInt(sc.nextLine());
                Produtos produtoEncontrado = null;

                for (Produtos p : listaProdutos) {
                    if (p.getCodigo() == codigo) {
                        produtoEncontrado = p;
                        break;
                    }
                }

                if (produtoEncontrado != null) {
                    int quantidade = carrinho.getOrDefault(produtoEncontrado, 0);
                    carrinho.put(produtoEncontrado, quantidade + 1);
                    System.out.println("Produto " + produtoEncontrado.getNome() + " adicionado ao carrinho.");

                    System.out.println("Deseja adicionar outro produto? (1-Sim / 0-Não)");
                    int resp = Integer.parseInt(sc.nextLine());
                    if (resp == 1) {
                        comprarProduto();
                    } else {
                        fecharPedido();
                    }
                } else {
                    System.out.println("Código não encontrado.");
                    Utilitarios.pausar(2);
                    Menu();
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida.");
                Menu();
            }
        } else {
            System.out.println("Não há produtos cadastrados.");
            Utilitarios.pausar(2);
            Menu();
        }
    }

    public static void visualizarCarrinho() {
        if (!carrinho.isEmpty()) {
            System.out.println("--- Produtos no Carrinho ---");
            for (Produtos p : carrinho.keySet()) {
                System.out.println("Produto: " + p.getNome() + " | Qtd: " + carrinho.get(p));
            }
        } else {
            System.out.println("Carrinho vazio!");
        }
        Utilitarios.pausar(2);
        Menu();
    }

    public static void fecharPedido() {
        double total = 0;
        System.out.println("\n--- Resumo do Pedido ---");
        for (Produtos p : carrinho.keySet()) {
            int qtd = carrinho.get(p);
            double subtotal = p.getPreco() * qtd;
            total += subtotal;
            System.out.println(p.getNome() + " [Qtd: " + qtd + "] - Subtotal: " + Utilitarios.doubleParaString(subtotal));
        }
        System.out.println("Total da compra: " + Utilitarios.doubleParaString(total));
        carrinho.clear();
        System.out.println("Obrigado pela preferência!");
        Utilitarios.pausar(3);
        Menu();
    }
}