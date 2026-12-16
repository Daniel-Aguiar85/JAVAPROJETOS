package MODULO2.Arrays;

public class ex2 {
    public static void main(String[] args) {
        int[] numeros = {10, 25, 30, 45};

        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }

        System.out.println("A soma de todos os valores é: " + soma);
    }
}
