package exercicio3;

public class Semente extends ProdutoX {

    private String cultivar;

    public Semente(String nome, double preco, String cultivar) {
        super(nome, preco, "Semente");
        this.cultivar = cultivar;
    }

    @Override
    public String toString() {
        return "Semente{" + super.toString() + ", cultivar='" + cultivar + "'}";
    }
}
