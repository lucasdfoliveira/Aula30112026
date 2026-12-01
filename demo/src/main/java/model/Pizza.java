package model;

import org.jetbrains.annotations.NotNull;

public record Pizza(
        @NotNull String name,
        double preco,
        String sabor
) {
}
