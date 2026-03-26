package exercicio4;

public class Main {

    public static void main(String[] args) {

        // Dicionário com valor Double (latências de roteadores em ms)
        DicionarioKV<Double> latencias = new DicionarioKV<>();

        boolean r1 = latencias.add("roteador-SP-01", 12.5);
        System.out.println("Inseriu 'roteador-SP-01': " + r1);          // true

        boolean r2 = latencias.add("roteador-RJ-02", 8.3);
        System.out.println("Inseriu 'roteador-RJ-02': " + r2);          // true

        // Tenta inserir chave duplicada
        boolean r3 = latencias.add("roteador-SP-01", 99.9);
        System.out.println("Inseriu 'roteador-SP-01' novamente: " + r3); // false

        System.out.println("Total de registros: " + latencias.tamanho()); // 2

        // Busca existente
        Par<Double> encontrado = latencias.buscarPorChave("roteador-RJ-02");
        System.out.println("Busca 'roteador-RJ-02': " + encontrado);

        // Busca inexistente
        Par<Double> naoEncontrado = latencias.buscarPorChave("roteador-AM-99");
        System.out.println("Busca 'roteador-AM-99': " + naoEncontrado);  // null
    }
}
