package MODULO1.Laboratório;

public class Laboratório3 {

    public static void main(String[] args) {

        int numero = 10;
        int cont = 0;
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                cont++;


            }
        }
        System.out.println("Divisores de " + numero + ": " + cont);

        //==========Valor_Primo

        int numero1 = 7;
        int div = 0;

        for (int i = 1; i <= numero1; i++) {
            if (numero1 % i == 0) div++;
        }

        System.out.println(div == 2 ? "O numero é primo" : "O numero não é primo");

    //==========Implementando a Lógica========

        int numero12 = 13;
        int divisores = 0;


        for (int i = 1; i <= numero12; i++) {
            if (numero12 % i == 0) divisores++;
        }


        if (divisores > 2) {
            System.out.println("Não é primo");
        } else {
            System.out.println("É primo");
        }
    }
}


