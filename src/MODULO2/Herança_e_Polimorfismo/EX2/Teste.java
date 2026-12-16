package MODULO2.Herança_e_Polimorfismo.EX2;

public class Teste {
    public static void main(String[] args) {
        // Criando a instância de MODULO1.Carro
        Carro meuCarro = new Carro();

        // Definindo o valor da marca (herdado de Veiculo)
        meuCarro.marca = "Volkswagen";

        // Chamando o método (herdado de Veiculo)
        meuCarro.mostrarMarca();
    }
}
