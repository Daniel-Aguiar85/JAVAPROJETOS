package MODULO1.Aula_7;

public class EX2 {
    public static void main(String[] args) {
        verificarNumero(10);
    }

    public static void verificarNumero( int num){
        if(num % 2==0 ){
            System.out.println("Par");
        } else{
            System.out.println("Impar");
        }
    }
}
