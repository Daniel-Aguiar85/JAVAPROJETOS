package MODULO2.Metodos;

import java.text.DecimalFormat;

public class CalculadoraCompras {

    public static void main(String[] args) {
        double precoProd = 29.90;
        int qtd = 3;

        double total = calcularTotal(precoProd, qtd);

        DecimalFormat df = new DecimalFormat("R$ #,##0.00");

        System.out.println("Produto: R$ " + precoProd);
        System.out.println("Quantidade: " + qtd);
        System.out.println("---------------------------");

        System.out.println("O valor total da compra é: " + df.format(total));
    }

    public static double calcularTotal(double preco, int quantidade) {
        return preco * quantidade;
    }
}
