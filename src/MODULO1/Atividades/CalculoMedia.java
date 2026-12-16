package MODULO1.Atividades;

import java.util.Scanner;

public class CalculoMedia {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("--- Sistema de Notas ---");
        System.out.print("Digite a nota 1: ");
        double n1 = entrada.nextDouble();

        System.out.print("Digite a nota 2: ");
        double n2 = entrada.nextDouble();

        System.out.print("Digite a nota 3: ");
        double n3 = entrada.nextDouble();

        System.out.print("Digite a nota 4: ");
        double n4 = entrada.nextDouble();

        double media = (n1 + n2 + n3 + n4) / 4;

        System.out.printf("\nMédia final: %.1f\n", media);

        if (media > 7.0) {
            System.out.println("Status: Aprovado");
        } else if (media >= 5.0 && media <= 6.0) {
            System.out.println("Status: Exame");
        } else if (media < 5.0) {
            System.out.println("Status: Reprovado");
        } else {
            System.out.println("Status: Em observação");
        }

        entrada.close();
    }
}