package org.example.admongodbp2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record PokemonRequest(
        @NotBlank String nombre,
        @NotEmpty List<@NotBlank String> tipo,
        @Min(1) int nivel,
        @NotEmpty List<@NotBlank String> habilidades,
        @NotBlank String trainerId
) {
}
