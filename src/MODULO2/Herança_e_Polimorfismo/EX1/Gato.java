package MODULO2.Herança_e_Polimorfismo.EX1;

class Gato extends Animal {
    public Gato() {
        this.nome = "Smigow";
    }

    @Override
    public void fazerSom() {
        System.out.println(this.nome + " diz: O Gato Miau");
    }
}
