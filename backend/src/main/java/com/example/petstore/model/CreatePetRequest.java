package com.example.petstore.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CreatePetRequest(
        @NotBlank
        @Size(max = 100)
        String name,
        @NotBlank
        @Size(max = 50)
        String species,
        @Size(max = 100)
        String breed,
        @NotNull
        @PositiveOrZero
        Integer quantityOnHand
) {
}
