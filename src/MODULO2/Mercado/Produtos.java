package MODULO2.Mercado;

import java.util.Objects;

public class Produtos {
    private static int contador = 1;

    private int codigo;
    private String nome;
    private double preco;

    public Produtos(String nome, double preco) {
        this.codigo = Produtos.contador;
        this.nome = nome;
        this.preco = preco;
        Produtos.contador++;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return this.preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getCodigo() {
        return this.codigo;
    }

    @Override
    public String toString() {
        // CORREÇÃO: Chamando o método da classe correta (Utilitarios)
        return "ID: " + this.getCodigo() +
                " | Nome: " + this.getNome() +
                " | Preço: " + Utilitarios.doubleParaString(this.getPreco());
    }

    // ESSENCIAL: Para o HashMap do Carrinho funcionar corretamente
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produtos produtos = (Produtos) o;
        return codigo == produtos.codigo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}