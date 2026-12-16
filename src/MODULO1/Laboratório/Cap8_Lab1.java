package MODULO1.Laboratório;

public class Cap8_Lab1 {

    public static int maiorNumero(int[] array) {
        int maior = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maior) {
                maior = array[i];
            }
        }
        return maior;
    }

    public static void main(String[] args) {
        int[] numeros = {12, 45, 7, 91, 23, 56, 102, 3};

        int resultado = maiorNumero(numeros);

        System.out.println("O maior número encontrado no array é: " + resultado);
    }
}
