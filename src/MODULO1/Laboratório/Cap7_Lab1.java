package MODULO1.Laboratório;

public class Cap7_Lab1 {

    public static void main(String[] args) {


        Cadastro c1 = new Cadastro();

        Cadastro c2 = new Cadastro("Ana", "Silva");

        Cadastro c3 = new Cadastro("Carlos", "Oliveira", 25);

        System.out.println("--- Dados dos Cadastros ---");
        c1.mostrar();
        c2.mostrar();
        c3.mostrar();
    }

}
