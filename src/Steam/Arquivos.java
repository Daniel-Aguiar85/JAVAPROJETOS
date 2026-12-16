package Steam;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Arquivos {

    public static void Salvar(ArrayList<Jogos> jogos) {

        try {
            FileWriter arquivo = new FileWriter("jogos.txt");

            for (Jogos j : jogos) {
                arquivo.write(j.nome + ";" + j.preço + ";" + j.genero + "\n");
            }
            arquivo.close();
            System.out.println("\nJogo Salvo com Sucesso !!!\n");

        } catch (IOException e) {
            System.out.println("\nErro ao Salvar o Jogo !!!\n");

        }
    }

    public static ArrayList<Jogos> carregar() {
        ArrayList<Jogos> jogos = new ArrayList<>();

        try {
            File jogo = new File("jogos.txt");
            Scanner leitor = new Scanner(jogo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] partes = linha.split(" ; ");

                String nome = partes[0];
                double preço = Double.parseDouble(partes[1]);
                String genero = partes[2];

                jogos.add(new Jogos(nome, preço, genero));
            }
            leitor.close();

        } catch (Exception e) {
            System.out.println("\nJogo ainda não Existe!!!\n");

        }
        return jogos;
    }
}