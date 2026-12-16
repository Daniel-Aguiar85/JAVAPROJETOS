package MODULO2.Interfaces.Calculavel;

public class Quadrado implements Calculavel {
    private double lado;

    // Construtor para receber o valor do lado
    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcular() {
        return lado * lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }
}