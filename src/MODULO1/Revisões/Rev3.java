package MODULO1.Revisões;

import java.util.Scanner;

public class Rev3 {
    public static void main(String[] args) {

        String nickname = "Gelado";
        int pontuacao = 100;
        String jogo_favorito = "FIFA 18";

        System.out.println( nickname );
        System.out.println( pontuacao);
        System.out.println( jogo_favorito );


    //============ex1===================

        Scanner sc = new Scanner(System.in);

        System.out.println("Qual o nome do jogador: ");
        String nome_jogador = sc.nextLine();

        System.out.println("O nome é "+ nome_jogador);

        System.out.println("Qual sua pontuação: ");
        int pontos = sc.nextInt();

        System.out.println("A pontuação do é:"+ pontos);

        sc.nextLine();
        System.out.println("Qual é o seu jogo favorito:");
        String jogo = sc.nextLine();
        System.out.println("O jogo desse jogador é: "+ jogo);


    //================EX2========================



    }

}
