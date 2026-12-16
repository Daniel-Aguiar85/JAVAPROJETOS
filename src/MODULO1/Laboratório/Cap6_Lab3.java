package MODULO1.Laboratório;

public class Cap6_Lab3 {

    public static void main(String[] args) {
        // Criando e configurando Aluno 1
        Aluno a1 = new Aluno();
        a1.setNome("João");
        a1.contadorDeAlunos++;
        a1.imprimeAluno();
        System.out.println("Contador: " + a1.contadorDeAlunos);

        // Criando e configurando Aluno 2
        Aluno a2 = new Aluno();
        a2.setNome("Maria");
        a2.contadorDeAlunos++;
        a2.imprimeAluno();
        System.out.println("Contador: " + a2.contadorDeAlunos);

        // Criando e configurando Aluno 3
        Aluno a3 = new Aluno();
        a3.setNome("Marcos");
        a3.contadorDeAlunos++;
        a3.imprimeAluno();
        System.out.println("Contador: " + a3.contadorDeAlunos);

        // Acesso direto pela classe
        System.out.println("Total Final: " + Aluno.contadorDeAlunos);
    }
}
