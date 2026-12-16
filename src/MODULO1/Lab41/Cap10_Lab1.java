package MODULO1.Lab41;

public class Cap10_Lab1 {
    public static void main(String[] args) {
        // Declaração do tipo Interface, mas instância da classe específica
        Imprimivel doc1 = new Relatorio();
        Imprimivel doc2 = new Grafico();

        // Invocando o polimorfismo
        doc1.imprimir();
        doc2.imprimir();
    }
}
