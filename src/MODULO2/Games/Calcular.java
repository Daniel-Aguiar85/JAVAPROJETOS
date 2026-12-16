package MODULO2.Games;

import java.util.Random;

public class Calcular {
    private int dificuldade;
    private int valor1;
    private int valor2;
    private int operacao;
    private int resultado;

    // CONSTRUTOR: Apenas inicializa os valores
    public Calcular(int dificuldade) {
        Random rand = new Random();
        this.dificuldade = dificuldade;
        this.operacao = rand.nextInt(3); // 0-Somar, 1-Subtrair, 2-Multiplicar

        if (dificuldade == 1) {
            this.valor1 = rand.nextInt(10);
            this.valor2 = rand.nextInt(10);
        } else if (dificuldade == 2) {
            this.valor1 = rand.nextInt(100);
            this.valor2 = rand.nextInt(100);
        } else if (dificuldade == 3) {
            this.valor1 = rand.nextInt(1000);
            this.valor2 = rand.nextInt(1000);
        } else {
            this.valor1 = rand.nextInt(10000);
            this.valor2 = rand.nextInt(10000);
        }
    }

    // MÉTODOS DE OPERAÇÃO (Devem ficar fora do construtor)
    public boolean Somar(int resposta) {
        this.resultado = this.getValor1() + this.getValor2();
        return verificar(resposta);
    }

    public boolean subtrair(int resposta) {
        this.resultado = this.getValor1() - this.getValor2();
        return verificar(resposta);
    }

    public boolean multiplicar(int resposta) {
        this.resultado = this.getValor1() * this.getValor2();
        return verificar(resposta);
    }

    // Método auxiliar privado
    private boolean verificar(int respostaUsuario) {
        if (respostaUsuario == this.resultado) {
            System.out.println("Resposta Correta!");
            return true;
        } else {
            System.out.println("Resposta Errada!");
            System.out.println("O resultado era: " + this.resultado);
            return false;
        }
    }

    // Getters
    public int getDificuldade() { return dificuldade; }
    public int getValor1() { return valor1; }
    public int getValor2() { return valor2; }
    public int getOperacao() { return operacao; }
    public int getResultado() { return resultado; }

    @Override
    public String toString() {
        String op;
        if (this.operacao == 0) op = "Somar";
        else if (this.operacao == 1) op = "Subtrair";
        else if (this.operacao == 2) op = "Multiplicar";
        else op = "Desconhecida";

        return "Valor 1: " + this.valor1 +
                "\nValor 2: " + this.valor2 +
                "\nDificuldade: " + this.dificuldade +
                "\nOperação: " + op;
    }
}