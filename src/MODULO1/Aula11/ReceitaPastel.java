package MODULO1.Aula11;

public class ReceitaPastel {

    private String sabor;
    private double preco ;
    private String tamanho;
    private String recheio;

public ReceitaPastel(String Sabor, double preco, String  medio) {
    this.sabor = sabor;
    this.preco = preco;
    this.tamanho = tamanho;
    this.recheio = recheio;
}

 public ReceitaPastel(String completo, String sabor, double preco, String tamanho)
    {
        this.sabor = sabor;
        this.preco = preco;
        this.tamanho = tamanho;
        this.recheio = recheio;
    }

    public void MostrarPastel(){
    System.out.println("Tamanho: " + tamanho);
    System.out.println(" Sabor: "+ sabor);
    System.out.println("preco: "+ preco);
    System.out.println("recheio: "+ recheio);
}

}
