package MODULO1.lab39;



    public class Professor extends Pessoa {
        // 2. Atributos privados
        private float salario;
        private String disciplina;

        // 4. Construtor completo
        public Professor(String nome, int idade, char sexo, int numeroRG, String dataNasc, float salario, String disciplina) {
            // 5. Chamada ao super (criando o objeto RG 'on the fly')
            super(nome, idade, sexo, new RG(numeroRG, dataNasc));

            // 6. Atribuição dos atributos locais
            this.salario = salario;
            this.disciplina = disciplina;
        }

        // 3. Métodos Get e Set
        public float getSalario() {
            return salario;
        }

        public void setSalario(float salario) {
            this.salario = salario;
        }

        public String getDisciplina() {
            return disciplina;
        }

        public void setDisciplina(String disciplina) {
            this.disciplina = disciplina;
        }

        // 7. Implementação do método falar
        @Override
        public void falar(String fala) {
            System.out.println(getNome() + " diz: " + fala);
        }

        // 8. Implementação do método mostrarDados
        @Override
        public void mostrarDados() {
            System.out.println("--- Dados do Profissional ---");
            System.out.println("Nome: " + getNome());
            System.out.println("Idade: " + getIdade());
            System.out.println("Sexo: " + getSexo());
            System.out.println("RG: " + getRg().getNumero());
            System.out.println("Data de Nasc. do RG: " + getRg().getDataNasc());
            System.out.println("Salário: R$ " + salario);
            System.out.println("Disciplina: " + disciplina);
        }
    }

