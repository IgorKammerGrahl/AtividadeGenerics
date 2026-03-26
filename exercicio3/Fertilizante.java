package exercicio3;

// Subclasses de ProdutoX — tema Agrotech
public class Fertilizante extends ProdutoX {

    private String formulaNPK;

    public Fertilizante(String nome, double preco, String formulaNPK) {
        super(nome, preco, "Fertilizante");
        this.formulaNPK = formulaNPK;
    }

    @Override
    public String toString() {
        return "Fertilizante{" + super.toString() + ", npk='" + formulaNPK + "'}";
    }
}
