package MODULO1.Aula11;

public class Pastel {
    public static void main(String[] args){

        //Receita Pastel

        ReceitaPastel Simples = new ReceitaPastel("Queijo:", 12, "tamanho medio");

        ReceitaPastel Completo = new ReceitaPastel("Queijo,presunto,carne,ovo", "ovo", 12, "medio");


        System.out.println("Pastel Completo");
        Simples.MostrarPastel();
        System.out.println("\n---------------------------\n");
        System.out.println("Pastel Simples");
        Completo.MostrarPastel();

    }
}
