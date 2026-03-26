package exercicio1;

public class Main {

    public static void main(String[] args) {

        // T = Integer
        MeuArmazenamento<Integer> armazenamentoInt = new MeuArmazenamento<>(42);
        System.out.println("Integer: " + armazenamentoInt.getDado());

        // T = String
        MeuArmazenamento<String> armazenamentoStr = new MeuArmazenamento<>("192.168.1.1");
        System.out.println("String: " + armazenamentoStr.getDado());

        // T = Roteador (classe customizada)
        Roteador roteador = new Roteador("Cisco ASR 1000", 48, 10.0);
        MeuArmazenamento<Roteador> armazenamentoRoteador = new MeuArmazenamento<>(roteador);
        System.out.println("Roteador: " + armazenamentoRoteador.getDado());
    }
}
