package MODULO1.Revisões;

public class Rev1 {
    public static void main(String[] args){
        String nome_do_Aluno = "Paulo";
        String Sua_cidade = "Indaiatuba";
        String Area_de_interesse = "Tecnologia | MODULO2.Games";

        System.out.println("---Dados do Aluno---");
        System.out.println("Nome: " + nome_do_Aluno);
        System.out.println("Cidade: " + Sua_cidade);
        System.out.println("Area de interesse: "+ Area_de_interesse);

        //------------------ex2----------------------------

        System.out.println("Meu nome é: " + nome_do_Aluno +  "moro em: "+ Sua_cidade + "e minha àrea de interesse é: "+ Area_de_interesse);

        //--------------------EX3------------------------------
        int valor1 = 10;
        int valor2 = 5;
        int resultado = valor1 + valor2;

        System.out.println("Mostrar valores: "+ (valor1 + valor2) );
        System.out.println("Mostrar valores: "+ resultado );


        //--------------------EX4--------------------------------

        final String escola = "Avança_Tech";
        final int ano_nascimento = 1985;
        final double salario_minimo = 1621.00;

        System.out.println("Mostrar escola: " + escola);
        System.out.println("Mostrar ano: " + ano_nascimento);
        System.out.println("mostrar salário: " + salario_minimo);


    }
}
