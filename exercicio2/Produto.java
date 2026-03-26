package exercicio2;

import java.time.LocalDate;

// <T> representa o tipo do id — pode ser Integer ou String conforme o cliente
public class Produto<T> {

    private T id;
    private double valor;
    private LocalDate dataFabricacao;
    private LocalDate dataVencimento;

    public Produto(T id, double valor, LocalDate dataFabricacao, LocalDate dataVencimento) {
        this.id = id;
        this.valor = valor;
        this.dataFabricacao = dataFabricacao;
        this.dataVencimento = dataVencimento;
    }

    public T getId() { return id; }
    public double getValor() { return valor; }
    public LocalDate getDataFabricacao() { return dataFabricacao; }
    public LocalDate getDataVencimento() { return dataVencimento; }

    @Override
    public String toString() {
        return "Produto{id=" + id + " (" + id.getClass().getSimpleName() + ")" +
               ", valor=R$" + valor +
               ", fabricacao=" + dataFabricacao +
               ", vencimento=" + dataVencimento + "}";
    }
}
