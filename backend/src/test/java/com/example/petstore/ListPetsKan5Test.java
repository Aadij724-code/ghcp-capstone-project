package com.example.petstore;

import com.example.petstore.service.PetStoreService;
import com.example.petstore.web.PetController;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** KAN-5 / BR-001: GET /api/pets. */
@SpringBootTest
@AutoConfigureMockMvc
class ListPetsKan5Test {

    @Autowired
    private MockMvc mockMvc;

    /** AC1 + AC3: freshly started service lists seed pets Milo (1) and Luna (2) with all fields. */
    @Test
    void returnsSeedPetsWithDefinedFieldsOnStartup() throws Exception {
        mockMvc.perform(get("/api/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Milo"))
                .andExpect(jsonPath("$[0].species").value("cat"))
                .andExpect(jsonPath("$[0].breed").exists())
                .andExpect(jsonPath("$[0].quantityOnHand").isNumber())
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("Luna"))
                .andExpect(jsonPath("$[1].species").value("dog"))
                .andExpect(jsonPath("$[1].breed").exists())
                .andExpect(jsonPath("$[1].quantityOnHand").isNumber())
                .andExpect(jsonPath("$[*].name", containsInAnyOrder("Milo", "Luna")));
    }

    /** AC2: empty catalog returns 200 with []. Controlled state via a stubbed service. */
    @Test
    void returnsEmptyArrayWhenCatalogIsEmpty() throws Exception {
        PetStoreService emptyService = Mockito.mock(PetStoreService.class);
        Mockito.when(emptyService.findAll()).thenReturn(List.of());
        MockMvc isolated = MockMvcBuilders.standaloneSetup(new PetController(emptyService)).build();

        isolated.perform(get("/api/pets"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]", true));
    }
}
