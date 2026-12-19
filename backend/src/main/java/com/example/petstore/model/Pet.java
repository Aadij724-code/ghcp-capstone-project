package com.example.petstore.model;

public record Pet(
        Long id,
        String name,
        String species,
        String breed,
        Integer quantityOnHand
) {
}
