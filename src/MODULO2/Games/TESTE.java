package MODULO2.Games;

import java.util.Scanner;

public class TESTE {
    static Scanner teclado = new Scanner(System.in);
    static int pontos = 0;
    static Calcular calc;

    public static void main(String[] args) {
        TESTE.jogar();
    }

    public static void jogar() {
        System.out.println("----------------------------------");
        System.out.println("------- JOGO MATEMÁTICO ----------");
        System.out.println("----------------------------------");
        System.out.println("Informe o nível de dificuldade desejado (1, 2, 3 ou 4):");

        int dificuldade = teclado.nextInt();

        // Instancia o cálculo com a dificuldade escolhida
        calc = new Calcular(dificuldade);

        System.out.println("Responda ao seguinte desafio:");

        // Define qual símbolo mostrar baseado na operação sorteada
        String operacaoSimbolo = "";
        if (calc.getOperacao() == 0) operacaoSimbolo = "+";
        else if (calc.getOperacao() == 1) operacaoSimbolo = "-";
        else if (calc.getOperacao() == 2) operacaoSimbolo = "*";

        System.out.printf("%d %s %d = ?\n", calc.getValor1(), operacaoSimbolo, calc.getValor2());

        int resposta = teclado.nextInt();

        // Verifica a resposta usando os métodos da classe Calcular
        boolean acertou = false;

        if (calc.getOperacao() == 0) {
            acertou = calc.Somar(resposta);
        } else if (calc.getOperacao() == 1) {
            acertou = calc.subtrair(resposta);
        } else if (calc.getOperacao() == 2) {
            acertou = calc.multiplicar(resposta);
        }

        if (acertou) {
            pontos += 1;
            System.out.println("Você tem " + pontos + " ponto(s).");
        }

        System.out.println("Deseja continuar? [1 - Sim, 0 - Sair]");
        int continuar = teclado.nextInt();

        if (continuar == 1) {
            TESTE.jogar();
        } else {
            System.out.println("Você finalizou com " + pontos + " ponto(s).");
            System.out.println("Até a próxima!");
            System.exit(0);
        }
    }
}