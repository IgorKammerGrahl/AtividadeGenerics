package exercicio2;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Cliente legado: id como Integer
        Produto<Integer> produtoLegado = new Produto<>(
            101,
            49.90,
            LocalDate.of(2024, 1, 10),
            LocalDate.of(2025, 1, 10)
        );
        System.out.println("Cliente legado  -> " + produtoLegado);

        // Novo cliente: id como String (ex.: SKU alfanumérico)
        Produto<String> produtoNovo = new Produto<>(
            "SKU-AGT-2024-XZ",
            189.99,
            LocalDate.of(2024, 6, 1),
            LocalDate.of(2026, 6, 1)
        );
        System.out.println("Novo cliente    -> " + produtoNovo);
    }
}
