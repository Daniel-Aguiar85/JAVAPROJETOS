package MODULO2.Herança_e_Polimorfismo.EX1;

class Cachorro extends Animal {
    public Cachorro() {
        this.nome = "Balttazar";
    }

    @Override
    public void fazerSom() {
        System.out.println(this.nome + " diz: O cachorro late");
    }
}