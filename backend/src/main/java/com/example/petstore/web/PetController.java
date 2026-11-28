package com.example.petstore.web;

import com.example.petstore.model.CreatePetRequest;
import com.example.petstore.model.Pet;
import com.example.petstore.model.UpdateStockRequest;
import com.example.petstore.service.PetStoreService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    private final PetStoreService petStoreService;

    public PetController(PetStoreService petStoreService) {
        this.petStoreService = petStoreService;
    }

    @GetMapping
    public List<Pet> findAll() {
        return petStoreService.findAll();
    }

    @GetMapping("/{id}")
    public Pet findById(@PathVariable long id) {
        return petStoreService.findById(id)
                .orElseThrow(() -> new PetNotFoundException(id));
    }

    @PostMapping
    public ResponseEntity<Pet> create(@Valid @RequestBody CreatePetRequest request) {
        Pet created = petStoreService.create(request);
        return ResponseEntity.created(URI.create("/api/pets/" + created.id())).body(created);
    }

    @PatchMapping("/{id}/stock")
    public Pet updateStock(@PathVariable long id, @Valid @RequestBody UpdateStockRequest request) {
        return petStoreService.updateStock(id, request.quantityOnHand())
                .orElseThrow(() -> new PetNotFoundException(id));
    }
}
