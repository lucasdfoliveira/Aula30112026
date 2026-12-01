package model;

import PagamentoEnum.Pagamento;
import org.jetbrains.annotations.NotNull;

public record Refrigerante(
        @NotNull String name,
        double preco,
        Pagamento pagamento
) {
}
