package exercicio3;

public class Main {

    public static void main(String[] args) {

        // Pedido só aceita subtipos de ProdutoX
        Pedido<ProdutoX> pedido = new Pedido<>();

        pedido.adicionarItem(new Fertilizante("Ureia Granulada", 85.00, "46-0-0"));
        pedido.adicionarItem(new Semente("Soja RR2", 320.00, "M8210 IPRO"));
        pedido.adicionarItem(new Fertilizante("MAP", 210.00, "11-52-0"));

        System.out.println();
        pedido.mostrarItens();
    }
}
