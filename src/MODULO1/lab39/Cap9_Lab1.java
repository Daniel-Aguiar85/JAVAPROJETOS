package MODULO1.lab39;

public class Cap9_Lab1 {
    public static void main(String[] args) {
        // 2. Criando três objetos do tipo Pessoa
        // Usando Polimorfismo: Tipo Pessoa (Pai), Instância de Aluno/Professor (Filho)

        Pessoa p1 = new Aluno("João Silva", 20, 'M', 12345, "01/01/2004", 1200.50f, "Engenharia");
        Pessoa p2 = new Aluno("Maria Oliveira", 22, 'F', 67890, "15/05/2002", 1100.00f, "Direito");
        Pessoa p3 = new Professor("Dr. Daniel Amorim", 44, 'M', 11223, "06/12/1981", 8500.00f, "Programação Full Stack");

        // 3. Utilizando o método falar para cada objeto
        System.out.println("--- Testando o método falar() ---");
        p1.falar("Preciso de ajuda com o exercício!");
        p2.falar("Vou entregar o projeto amanhã.");
        p3.falar("Não esqueçam de estudar a herança em Java!");

        System.out.println(); 

        // 3. Mostrando os dados de cada objeto
        p1.mostrarDados();
        System.out.println();

        p2.mostrarDados();
        System.out.println();

        p3.mostrarDados();
    }
}