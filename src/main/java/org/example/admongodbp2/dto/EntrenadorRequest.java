package org.example.admongodbp2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record EntrenadorRequest(
        @NotBlank String nombre,
        @Min(0) int edad,
        @NotBlank String ciudad
) {
}
