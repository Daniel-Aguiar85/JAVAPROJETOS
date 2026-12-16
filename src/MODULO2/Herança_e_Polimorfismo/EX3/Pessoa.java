package MODULO2.Herança_e_Polimorfismo.EX3;

public class Pessoa {
    String nome;

    // Construtor que recebe o nome
    public Pessoa(String nome) {
        this.nome = nome;
    }

    public void apresentar() {
        System.out.println("Olá, meu nome é " + this.nome);
    }
}
