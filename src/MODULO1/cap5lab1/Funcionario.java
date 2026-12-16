package MODULO1.cap5lab1;

public class Funcionario {

    public String nome;
    public String sobrenome;
    public String cargo;
    public double salario;



        public static void main(String[] args) {
            // 2. Declarar e instanciar o objeto
            Funcionario func = new Funcionario();

            // 3. Determinar valores para os atributos
            func.nome = "Daniel";
            func.sobrenome = "Amorim";
            func.cargo = "Analista de Sistemas";
            func.salario = 5500.00;

            // 4. Imprimir os atributos na tela
            System.out.println("Dados do Funcionário:");
            System.out.println("Nome completo: " + func.nome + " " + func.sobrenome);
            System.out.println("Cargo: " + func.cargo);
            System.out.println("Salário: R$ " + func.salario);
        }

}
