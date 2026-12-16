package MODULO1.Aula11;

public class ReceitaBolo {

    private String cobertura;
    private String sabor;
    private double preco;
    private String peso;
    private String frutas;


    //Criando o construtor Simples
    public ReceitaBolo(String cobertura, String sabor  )
    {
        this.cobertura = cobertura;
        this.sabor = sabor;
        this.preco = preco;
        this.peso = "1kg";
        this.frutas = "Sem Frutas";
    }
    // Construtor Completo
    public ReceitaBolo(String cobertura, String sabor, double preco, String peso, String frutas)
    {
        this.cobertura = cobertura;
        this.sabor = sabor;
        this.preco = preco;
        this.peso = peso;
        this.frutas = frutas;



    }

    public void MostrarBolo(){
        System.out.println("Cobertura: " + cobertura);
        System.out.println(" Sabor: "+ sabor);
        System.out.println("preco: "+ preco);
        System.out.println("peso: "+ peso);

    }

}
