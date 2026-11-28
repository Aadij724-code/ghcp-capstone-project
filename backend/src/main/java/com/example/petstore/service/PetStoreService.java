package com.example.petstore.service;

import com.example.petstore.model.CreatePetRequest;
import com.example.petstore.model.Pet;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PetStoreService {

    private final AtomicLong nextId = new AtomicLong(2);
    private final ConcurrentMap<Long, Pet> pets = new ConcurrentHashMap<>();

    public PetStoreService() {
        pets.put(1L, new Pet(1L, "Milo", "cat", "Domestic shorthair", 3));
        pets.put(2L, new Pet(2L, "Luna", "dog", "Beagle", 2));
    }

    public List<Pet> findAll() {
        return pets.values().stream()
                .sorted(Comparator.comparing(Pet::id))
                .toList();
    }

    public Optional<Pet> findById(long id) {
        return Optional.ofNullable(pets.get(id));
    }

    public Pet create(CreatePetRequest request) {
        long id = nextId.incrementAndGet();
        Pet pet = new Pet(id, request.name(), request.species(), request.breed(), request.quantityOnHand());
        pets.put(id, pet);
        return pet;
    }

    public Optional<Pet> updateStock(long id, int quantityOnHand) {
        return Optional.ofNullable(pets.computeIfPresent(
                id,
                (petId, current) -> new Pet(
                        current.id(),
                        current.name(),
                        current.species(),
                        current.breed(),
                        quantityOnHand
                )
        ));
    }
}
