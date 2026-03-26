package exercicio4;

import java.util.ArrayList;

// Dicionário manual Key-Value: chave String única, valor genérico V
// Internamente usa ArrayList<Par<V>> — sem Map/HashMap
public class DicionarioKV<V> {

    private ArrayList<Par<V>> lista;

    public DicionarioKV() {
        this.lista = new ArrayList<>();
    }

    // Percorre a lista manualmente para verificar chave duplicada
    private boolean chaveExiste(String chave) {
        for (Par<V> par : lista) {
            if (par.getChave().equals(chave)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Insere chave-valor.
     * @return true se inseriu, false se a chave já existia.
     */
    public boolean add(String chave, V valor) {
        if (chaveExiste(chave)) {
            return false;
        }
        lista.add(new Par<>(chave, valor));
        return true;
    }

    /**
     * Busca pelo valor associado à chave.
     * @return Par encontrado ou null se não existir.
     */
    public Par<V> buscarPorChave(String chave) {
        for (Par<V> par : lista) {
            if (par.getChave().equals(chave)) {
                return par;
            }
        }
        return null;
    }

    public int tamanho() {
        return lista.size();
    }
}
