package exercicio1;

// Classe customizada de tema Redes de Computadores
public class Roteador {

    private String modelo;
    private int portas;
    private double throughputGbps;

    public Roteador(String modelo, int portas, double throughputGbps) {
        this.modelo = modelo;
        this.portas = portas;
        this.throughputGbps = throughputGbps;
    }

    @Override
    public String toString() {
        return "Roteador{modelo='" + modelo + "', portas=" + portas +
               ", throughput=" + throughputGbps + " Gbps}";
    }
}
