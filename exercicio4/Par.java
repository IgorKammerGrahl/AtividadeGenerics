package exercicio4;

// Par interno que guarda uma chave String e um valor genérico V
public class Par<V> {

    private String chave;
    private V valor;

    public Par(String chave, V valor) {
        this.chave = chave;
        this.valor = valor;
    }

    public String getChave() { return chave; }
    public V getValor() { return valor; }

    @Override
    public String toString() {
        return "Par{chave='" + chave + "', valor=" + valor + "}";
    }
}
