package MODULO2.Herança_e_Polimorfismo.EX3;

public class Aluno extends Pessoa {
    // 2 - Atributo específico
    String curso;

    // Construtor do Aluno
    public Aluno(String nome, String curso) {
        super(nome); // Passa o nome para o construtor da classe Pessoa
        this.curso = curso;
    }
}
