package MODULO2.Try_Catch;

import java.lang.ArithmeticException;
import java.util.Scanner;

public class DivisaoExata {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        try {
            System.out.print("Digite o primeiro número (dividendo): ");
            int num1 = leitor.nextInt();

            System.out.print("Digite o segundo número (divisor): ");
            int num2 = leitor.nextInt();

            int resultado = num1 / num2;
            System.out.println("O resultado da divisão é: " + resultado);

        }
        catch (ArithmeticException e) {
            System.err.println("Erro: Não podemos Dividir numeros Por 0");
        }
        catch (java.util.InputMismatchException e) {
            System.err.println("Erro: Por favor, digite apenas números inteiros.");
        }
        finally {
            leitor.close();
        }
    }
}
