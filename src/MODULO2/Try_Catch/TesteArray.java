package MODULO2.Try_Catch;

import java.util.Scanner;

// Mudei de 9TesteArray para TesteArray9 ou apenas TesteArray
public class TesteArray {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int[] numeros = {10, 20, 30};

        try {
            System.out.print("Digite o índice do array que deseja ver (0 a 2): ");
            int indice = leitor.nextInt();

            System.out.println("O valor na posição " + indice + " é: " + numeros[indice]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Erro: Número digitado fora do limite do Array!");
        } finally {
            leitor.close();
            System.out.println("Leitor fechado.");
        }
    }
}