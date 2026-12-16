package MODULO2.Try_Catch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ValidacaoNumero {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        try {
            System.out.print("Digite um número inteiro: ");
            int numero = leitor.nextInt();

            System.out.println("Sucesso! Você digitou o número: " + numero);

        }
        catch (InputMismatchException e) {
            System.err.println("Erro: Você não digitou um número inteiro válido!");
        }
        finally {
            leitor.close();
        }
    }
}
