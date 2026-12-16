package MODULO2.Herança_e_Polimorfismo.EX1;

public class Teste {
    public static void main(String[] args) {
        // Criando o objeto Cachorro
        Cachorro meuCachorro = new Cachorro();

        System.out.println("--- Testando o som do Cachorro ---");
        meuCachorro.fazerSom();

        // Testando os demais para verificar o polimorfismo
        System.out.println("\n--- Testando os outros animais ---");
        Gato meuGato = new Gato();
        Papagaio meuPapagaio = new Papagaio();

        meuGato.fazerSom();
        meuPapagaio.fazerSom();
    }
}
