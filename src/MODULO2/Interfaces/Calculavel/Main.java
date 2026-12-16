package MODULO2.Interfaces.Calculavel;

public class Main {
    public static void main(String[] args) {
        Calculavel meuQuadrado = new Quadrado(18.0);

        System.out.println("A área do quadrado é: " + meuQuadrado.calcular());
    }
}
