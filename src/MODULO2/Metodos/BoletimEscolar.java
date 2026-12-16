package MODULO2.Metodos;

public class BoletimEscolar {

    public static void main(String[] args) {
        double[] notas = {8.5, 6.0, 7.5};

        double mediaFinal = calcularMedia(notas);

        String situacao = verificarSituacao(mediaFinal);

        System.out.printf("Média do aluno: %.1f%n", mediaFinal);
        System.out.println("Situação: " + situacao);
    }

    public static double calcularMedia(double[] notasArray) {
        double soma = 0;
        for (double nota : notasArray) {
            soma += nota;
        }
        return soma / notasArray.length;
    }

    public static String verificarSituacao(double media) {
        if (media >= 7.0) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }
}
