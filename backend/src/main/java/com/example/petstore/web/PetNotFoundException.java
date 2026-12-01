package com.example.petstore.web;

public class PetNotFoundException extends RuntimeException {

    public PetNotFoundException(long id) {
        super("Pet with id " + id + " was not found.");
    }
}
