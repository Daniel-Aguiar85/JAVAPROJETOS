package MODULO2.Herança_e_Polimorfismo.EX1;

class Papagaio extends Animal {
    public Papagaio() {
        this.nome = "Tagarella";
    }

    @Override
    public void fazerSom() {
        System.out.println(this.nome + " diz: O Papagaio Grita");
    }
}