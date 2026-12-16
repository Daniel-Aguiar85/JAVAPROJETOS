package MODULO1.Atividades;

public class Veículo1 {
    public static void main(String[] args) {
        Veículo carro1 = new Veículo("Toyota", "Corolla", 2024);

        Veículo carro2 = new Veículo("Ford", "Mustang", 1969);

        System.out.println("=== Cadastro de Veículos ===");
        carro1.exibirDetalhes();
        carro2.exibirDetalhes();

        System.out.println("\n--- Atualizando modelo do MODULO1.Carro 2 ---");
        carro2.setModelo("Mustang Mach-E");

        System.out.println("Novo modelo do veículo 2: " + carro2.getModelo());
    }
}