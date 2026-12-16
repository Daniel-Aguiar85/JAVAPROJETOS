package MODULO1.lab39;

public abstract class Pessoa {
    // 1. Atributos
    private String nome;
    private int idade;
    private char sexo;
    private RG rg;

    // 3. Construtor
    public Pessoa(String nome, int idade, char sexo, RG rg) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
        this.rg = rg;
    }

    // 2. Métodos Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public RG getRg() {
        return rg;
    }

    public void setRg(RG rg) {
        this.rg = rg;
    }

    // 4. Métodos Abstratos (não possuem corpo { }, apenas a assinatura)
    public abstract void falar(String fala);

    public abstract void mostrarDados();
}