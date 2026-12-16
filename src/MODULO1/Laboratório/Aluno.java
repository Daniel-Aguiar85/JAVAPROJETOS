package MODULO1.Laboratório;

class Aluno {
    private String nome;
    public static int contadorDeAlunos;

    public void setNome(String nome) { this.nome = nome; }
    public String getNome() { return nome; }

    public void imprimeAluno() {
        System.out.println("Aluno: " + nome);
    }
}
