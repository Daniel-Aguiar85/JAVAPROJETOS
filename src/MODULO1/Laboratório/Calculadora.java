package MODULO1.Laboratório;

public class Calculadora {

    public int somar(int a, int b) {
        return a + b;
    }
    public int subtrair(int a, int b) {
        return a - b;
    }
    public int multiplicar(int a, int b) {
        return a * b;
    }
    public int dividir(int a, int b) {
        if (b == 0) {
            System.out.println("Erro: Divisão por zero!");
            return 0;
        }
        return a / b;
    }
    public static void main(String[] args) {
        // 2. Instanciando o objeto da classe Calculadora
        Calculadora calc = new Calculadora();

        // 3. Usando os métodos e exibindo os resultados
        int soma = calc.somar(10, 5);
        int sub  = calc.subtrair(10, 5);
        int mult = calc.multiplicar(10, 5);
        int div  = calc.dividir(10, 5);

        System.out.println("Resultado da Soma: " + soma);
        System.out.println("Resultado da Subtração: " + sub);
        System.out.println("Resultado da Multiplicação: " + mult);
        System.out.println("Resultado da Divisão: " + div);
    }

    //===========Laboratorio8===================


    public double subtrair(double a, double b) {
        return a - b;
    }


    public double subtrair(int a, double b) {
        return a - b;
    }


    public double subtrair(double a, int b) {
        return a - b;
    }


}
