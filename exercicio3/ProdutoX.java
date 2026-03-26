package exercicio3;

// Superclasse base — tema Agrotech
public class ProdutoX {

    private String nome;
    private double precoUnitario;
    private String categoria;

    public ProdutoX(String nome, double precoUnitario, String categoria) {
        this.nome = nome;
        this.precoUnitario = precoUnitario;
        this.categoria = categoria;
    }

    public String getNome() { return nome; }
    public double getPrecoUnitario() { return precoUnitario; }
    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return "ProdutoX{nome='" + nome + "', preco=R$" + precoUnitario +
               ", categoria='" + categoria + "'}";
    }
}
