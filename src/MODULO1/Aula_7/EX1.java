package MODULO1.Aula_7;

public class EX1 {
    public static void main(String[] args) {
        System.out.println( Somar(18, 22));
        System.out.println( Subtrair (25,15));
        System.out.println( Multiplicar (45, 2));
        System.out.println( Dividir (86,4));
    }

    public int devolverValor(){
        int valor = 10;
        return valor;
    }

    public static int Somar( int a, int b ){
        return a + b;
    }

    public static int Subtrair( int a, int b ){
        return a - b;
    }

    public static int Multiplicar( int a, int b){
        return a * b;
    }
    public static int Dividir( int a, int b){
        return a / b;
    }
}
