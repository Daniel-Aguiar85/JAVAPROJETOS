package MODULO1.Revisões;

public class Rev2 {
    public static void main(String[] args){

        int numero_alunos = 30;
        int qtd_computadores = 25;
        int resultado = numero_alunos + qtd_computadores;

        System.out.println("Numero de Alunos e computadores: "+ resultado);

        //-------------------------EX2-----------------------------------

        double Preço_de_um_produto = 25.90;
        double Valor_do_desconto  = 5.50;
        double preço_final = Preço_de_um_produto - Valor_do_desconto;

        System.out.println("O preço final com desconto é : R$ " +preço_final);

        //--------------------EX3------------------------------------


            String nome_do_jogo = "Mario 64";
            String nome_da_empresa_desenvolvedora = " Nintendo. ";


        System.out.println("O Jogo " + nome_do_jogo + ",foi desenvolvido pela empresa" + nome_da_empresa_desenvolvedora);

        //-------------------EX4---------------------------------

        boolean logado = false;
        boolean é_maior_de_idade = true;

        System.out.println("O usuário está logado : "+ logado);

        System.out.println("O usuário é maior de idade: "+ é_maior_de_idade);

        //------------------EX5------------------------------

        String nome_do_produto = "Panela";
        int quantidade = 15;
        double valor = 18.90;

        double total = quantidade * valor;

        System.out.println("O produto é: " + nome_do_produto);
        System.out.println("A quantidade comprada foi: " + quantidade );
        System.out.println("O total é: "+ (quantidade * valor) );











    }
}
