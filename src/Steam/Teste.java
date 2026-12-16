package Steam;

public class Teste {

    public static void main(String[] args) {
        // 1. Passando os 3 parâmetros separadamente (String, double, String)
        Jogos j1 = new Jogos("FIFA", 500.0, "EASport");

        // 2. Só funciona se você tiver um "public Jogos() {}" na classe Jogos
        Jogos j2 = new Jogos();

        // 3. Só funciona se você tiver um construtor que aceite apenas 1 String
        Jogos j3 = new Jogos("Just Dance");

        j1.mostrar();

        // Removi o teste() porque ele não existe nesta classe
    }
}