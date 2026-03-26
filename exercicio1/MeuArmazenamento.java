package exercicio1;

// O parâmetro <T> é o "tipo genérico" — o Java substitui T pelo tipo real na hora de compilar
public class MeuArmazenamento<T> {

    private T dado;

    public MeuArmazenamento(T dado) {
        this.dado = dado;
    }

    public T getDado() {
        return dado;
    }

    public void setDado(T dado) {
        this.dado = dado;
    }

    @Override
    public String toString() {
        return "MeuArmazenamento{dado=" + dado + "}";
    }
}
