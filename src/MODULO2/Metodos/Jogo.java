package MODULO2.Metodos;

public class Jogo {

    public static void main(String[] args) {
        int vidaPersonagem = 85;
        int pocaoCura = 30;

        vidaPersonagem = curarJogador(vidaPersonagem, pocaoCura);

        System.out.println("Vida atualizada: " + vidaPersonagem);
    }

    public static int curarJogador(int vidaAtual, int quantidadeCura) {
        int novaVida = vidaAtual + quantidadeCura;

        if (novaVida > 100) {
            return 100;
        } else {
            return novaVida;
        }
    }
}
