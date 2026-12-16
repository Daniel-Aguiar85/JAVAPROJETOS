package MODULO1.Laboratório;

public class Cap8Lab02 {

    public static void main(String[] args) {
        if (args.length > 0) {

            int soma = 0;

            for (int i = 0; i < args.length; i++) {
                soma += Integer.parseInt(args[i]);
            }

            double media = (double) soma / args.length;

            System.out.println("Soma total: " + soma);
            System.out.println("Média das idades: " + media);

        } else {
            System.out.println("Entre com valores válidos para as idades.");
        }
    }
}
