package model;

import org.jetbrains.annotations.NotNull;

public record Hamburguer(
        @NotNull String name,
        double preco,
        String tipoDeCarne
) {
}
