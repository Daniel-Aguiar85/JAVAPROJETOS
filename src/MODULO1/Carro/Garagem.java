package MODULO1.Carro;

public class Garagem {

    Carro carroPasseio;
    Carro carroUtilitario;

    public static void main(String[] args) {
        Garagem g = new Garagem();

        g.carroPasseio = new Carro();
        g.carroPasseio.modelo = "Fusca";

        g.carroUtilitario = new Carro();
        g.carroUtilitario.modelo = "Fiorino";

        System.out.println("Sucesso: " + g.carroPasseio.modelo);
    }
}
