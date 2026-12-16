package MODULO1.Laboratório;

public class Laboratório4 {

    public static void main(String[] args) {
        System.out.println("Anos em que ocorreram a Copa do Mundo:");

        // Iniciado em 1930,  até 2026
        for (int ano = 1930; ano <= 2026; ano += 4) {

            // Verificação dos anos em que não houve Copa (1942 e 1946)
            if (ano == 1942 || ano == 1946) {
                continue;
            }

            System.out.println("Copa do Mundo de " + ano);
        }
    }
}
