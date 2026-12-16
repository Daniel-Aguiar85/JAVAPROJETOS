package MODULO2.Herança_e_Polimorfismo.EX3;

public class Main {
    public static void main(String[] args) {
        // Criando o objeto Aluno
        Aluno aluno1 = new Aluno("Daniel Amorim", "Ciência da Computação");

        // Chamando o método herdado de Pessoa
        aluno1.apresentar();

        // Acessando o atributo específico de Aluno
        System.out.println("Estudo o curso de: " + aluno1.curso);
    }
}
