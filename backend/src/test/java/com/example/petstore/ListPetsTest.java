package com.example.petstore;

import com.example.petstore.model.Pet;
import com.example.petstore.service.PetStoreService;
import com.example.petstore.web.PetController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.nullValue;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Focused acceptance tests for KAN-5 / BR-001: GET /api/pets. */
@WebMvcTest(PetController.class)
class ListPetsTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PetStoreService petStoreService;

    @Test
    void returnsCatalogPetsWithDefinedFieldsIncludingNullBreed() throws Exception {
        when(petStoreService.findAll()).thenReturn(List.of(
                new Pet(1L, "Milo", "cat", "Domestic shorthair", 3),
                new Pet(2L, "Pip", "rabbit", null, 0)));

        mockMvc.perform(get("/api/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Milo"))
                .andExpect(jsonPath("$[0].species").value("cat"))
                .andExpect(jsonPath("$[0].breed").value("Domestic shorthair"))
                .andExpect(jsonPath("$[0].quantityOnHand").value(3))
                .andExpect(jsonPath("$[1].breed").hasJsonPath())
                .andExpect(jsonPath("$[1].breed").value(nullValue()))
                .andExpect(jsonPath("$[1].quantityOnHand").value(0));
    }

    @Test
    void returnsEmptyJsonArrayWhenCatalogIsEmpty() throws Exception {
        when(petStoreService.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/pets"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]", true));
    }
}
