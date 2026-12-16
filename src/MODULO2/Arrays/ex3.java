package MODULO2.Arrays;

public class ex3 {
    public static void main(String[] args) {
        int[] numeros = {12, 45, 7, 89, 23};

        int maior = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }

        System.out.println("O maior valor dentro do array é: " + maior);
    }
}
