public class Imovel {
    private int id;
    private String endereco;
    private String tipo;
    private double valorAluguel;
    
    public Imovel(int id, String endereco, String tipo, double valorAluguel) {
        this.id = id;
        this.endereco = endereco;
        this.tipo = tipo;
        this.valorAluguel = valorAluguel;
    }


    public void exibirDados() {
        System.out.println("---------------------------");
        System.out.println("ID: " + id);
        System.out.println("Endereço: " + endereco);
        System.out.println("Tipo: " + tipo);
        System.out.printf("Valor do Aluguel: R$ %.2f%n", valorAluguel);
        System.out.println("---------------------------");
    }

    public int getId() { return id; }
    public String getEndereco() { return endereco; }
    public String getTipo() { return tipo; }
    public double getValorAluguel() { return valorAluguel; }
}