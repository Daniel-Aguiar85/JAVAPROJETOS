package MODULO1.Aula11;

public class Bolo {
    public static void main(String[] args){


       ReceitaBolo boloCompleto = new ReceitaBolo("Chocolate","Cenoura");

       ReceitaBolo boloSimples = new ReceitaBolo("chantilly","abacaxi", 30.00, "2.5kg",  "Morango");

        System.out.println("Bolo Completo");
        boloCompleto.MostrarBolo();
        System.out.println("\n---------------------------\n");
        System.out.println("Bolo Simples");
        boloSimples.MostrarBolo();

    }
}
