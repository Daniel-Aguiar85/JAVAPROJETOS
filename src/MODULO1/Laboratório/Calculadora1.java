package MODULO1.Laboratório;

public class Calculadora1 {

    public double subtrair(double a, double b) {
        return a - b;
    }


    public double subtrair(int a, double b) {
        return a - b;
    }


    public double subtrair(double a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();


        double res1 = calc.subtrair(10.5, 5.2);    // Chama (double, double)
        double res2 = calc.subtrair(10, 2.5);      // Chama (int, double)
        double res3 = calc.subtrair(15.8, 5);      // Chama (double, int)


        System.out.println("Resultado 1 (double, double): " + res1);
        System.out.println("Resultado 2 (int, double): " + res2);
        System.out.println("Resultado 3 (double, int): " + res3);
    }
}
