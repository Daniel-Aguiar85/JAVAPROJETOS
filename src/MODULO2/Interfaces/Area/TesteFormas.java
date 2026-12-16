package MODULO2.Interfaces.Area;

public class TesteFormas {
    public static void main(String[] args) {
        Forma s1 = new Circulo(3.0);
        Forma s2 = new Retangulo(4.0, 5.0);

        System.out.printf("Área do Círculo: %.2f%n", s1.area());
        System.out.printf("Área do Retângulo: %.2f%n", s2.area());
    }
}
