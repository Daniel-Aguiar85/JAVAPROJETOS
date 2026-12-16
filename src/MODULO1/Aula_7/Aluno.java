package MODULO1.Aula_7;

public class Aluno {
    private String nome;
    public static int contagemAlunos = 0;


    public Aluno(String nome){
        this.nome  = nome;
        contagemAlunos++;
    }

    public String getNome() {
        return nome;

    }

        public void setNome(){
            this.nome = nome;
        }

}
