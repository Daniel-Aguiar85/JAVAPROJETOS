package Steam;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);
    static ArrayList<Jogos> jogos = new ArrayList<>();

    public static void main(String[] args) {

        // Carregar os Jogos que ja estão salvos
        jogos = Arquivos.carregar();

        int opcao = 0;
        while (opcao != 5) {
            System.out.println("\n=============👻 Steam Tech 👻============");
            System.out.println("1 - Adicionar um jogo");
            System.out.println("2 - Listar Jogos");
            System.out.println("3 - Remover um Jogo");
            System.out.println("4 - Salvar os Jogos");
            System.out.println("5 - Sair do Sistema");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = teclado.nextInt();
                teclado.nextLine(); // Limpa o buffer do Enter

                switch (opcao) {
                    case 1:
                        adicionarJogo();
                        break;
                    case 2:
                        listarJogos();
                        break;
                    case 3:
                        removerJogo();
                        break;
                    case 4:
                        Arquivos.Salvar(jogos);
                        break;
                    case 5:
                        System.out.println("Saindo do Sistema...");
                        break;
                    default:
                        System.out.println("Valor Inválido!!!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Erro: Digite apenas números inteiros!");
                teclado.nextLine(); // CRITICO: Limpa o erro do scanner para não travar
                opcao = 0; // Mantém o loop rodando
            }
        }
    }

    public static void adicionarJogo() {
        System.out.println("\n====== Adicionando um Jogo =====");
        System.out.print("Digite o nome do Jogo: ");
        String nome = teclado.nextLine();

        System.out.print("Digite o preço do Jogo: ");
        double preco = teclado.nextDouble();
        teclado.nextLine(); // Limpa buffer

        System.out.print("Digite o Gênero do Jogo: ");
        String genero = teclado.nextLine();

        jogos.add(new Jogos(nome, preco, genero));
        System.out.println("\nJogo Adicionado com Sucesso!!! 😎\n");
    }

    public static void listarJogos() {
        if (jogos.isEmpty()) {
            System.out.println("\nNenhum Jogo Cadastrado!!!");
            return;
        }
        System.out.println("\n--- Lista de Jogos ---");
        for (int i = 0; i < jogos.size(); i++) {
            System.out.print(i + " - ");
            jogos.get(i).mostrar();
        }
    }

    public static void removerJogo() {
        listarJogos();
        if (jogos.isEmpty()) return;

        try {
            System.out.print("\nDigite o índice do jogo para remover: ");
            int index = teclado.nextInt();
            teclado.nextLine();

            if (index >= 0 && index < jogos.size()) {
                jogos.remove(index);
                System.out.println("Jogo removido!");
            } else {
                System.out.println("Índice inválido.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro na remoção.");
            teclado.nextLine();
        }
    }
}