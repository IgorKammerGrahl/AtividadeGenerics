package exercicio3;

import java.util.ArrayList;
import java.util.List;

// "extends ProdutoX" é o bounded type parameter — garante que só produtos da hierarquia de ProdutoX entrem na lista
public class Pedido<T extends ProdutoX> {

    private List<T> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(T produto) {
        itens.add(produto);
        System.out.println("Item adicionado: " + produto.getNome());
    }

    public void mostrarItens() {
        System.out.println("=== Itens do Pedido ===");
        if (itens.isEmpty()) {
            System.out.println("Pedido vazio.");
            return;
        }
        for (T item : itens) {
            System.out.println("  " + item);
        }
        System.out.println("Total de itens: " + itens.size());
    }
}
