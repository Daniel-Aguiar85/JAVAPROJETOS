package Steam;

public class Jogos {
    String nome;
    double preço;
    String genero;

    public Jogos(String nome, double preço, String genero){
        this.nome = nome;
        this.preço = preço;
        this.genero = genero;

    }

    public Jogos(){}

    public Jogos(String nome){
        this.nome = nome;
    }

    void mostrar(){
        System.out.println("Nome: " + this.nome);
    }

}
