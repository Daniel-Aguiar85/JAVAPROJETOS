package MODULO1.lab39;

public class Aluno extends Pessoa {
    // 2. Atributos privados
    private float mensalidade;
    private String curso;

    // 4. Construtor
    public Aluno(String nome, int idade, char sexo, int numeroRG, String dataNasc, float mensalidade, String curso) {
        // 5. Chamada ao super criando o objeto RG
        super(nome, idade, sexo, new RG(numeroRG, dataNasc));

        // 6. Atribuição dos atributos específicos
        this.mensalidade = mensalidade;
        this.curso = curso;
    }

    // 3. Métodos Get e Set
    public float getMensalidade() {
        return mensalidade;
    }

    public void setMensalidade(float mensalidade) {
        this.mensalidade = mensalidade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    // 7. Implementação do método falar
    @Override
    public void falar(String fala) {
        System.out.println("O aluno " + getNome() + " diz: " + fala);
    }

    // 8. Implementação do método mostrarDados
    @Override
    public void mostrarDados() {
        System.out.println("=== Dados do Aluno ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Idade: " + getIdade());
        System.out.println("Sexo: " + getSexo());
        // Acessando dados do objeto RG via composição
        System.out.println("RG: " + getRg().getNumero());
        System.out.println("Data Nasc. RG: " + getRg().getDataNasc());
        System.out.println("Curso: " + curso);
        System.out.println("Mensalidade: R$ " + mensalidade);
    }
}