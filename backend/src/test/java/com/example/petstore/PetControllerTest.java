package com.example.petstore;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class PetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void listsSeededPets() throws Exception {
        mockMvc.perform(get("/api/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Milo"))
                .andExpect(jsonPath("$[1].name").value("Luna"));
    }

    @Test
    void returnsPetByIdAndNotFoundForUnknownId() throws Exception {
        mockMvc.perform(get("/api/pets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.species").value("cat"))
                .andExpect(jsonPath("$.quantityOnHand").value(3));

        mockMvc.perform(get("/api/pets/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("not_found"));
    }

    @Test
    void createsPetAndReturnsLocation() throws Exception {
        String request = """
                {
                  "name": "Pip",
                  "species": "rabbit",
                  "breed": "Mini lop",
                  "quantityOnHand": 4
                }
                """;

        MvcResult result = mockMvc.perform(post("/api/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Pip"))
                .andExpect(jsonPath("$.quantityOnHand").value(4))
                .andExpect(header().string("Location", matchesPattern("/api/pets/\\d+")))
                .andReturn();

        long id = objectMapper.readTree(result.getResponse().getContentAsString()).get("id").asLong();
        mockMvc.perform(get("/api/pets/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Pip"));
    }

    @Test
    void rejectsInvalidPetWithoutCreatingIt() throws Exception {
        String request = """
                {
                  "name": " ",
                  "species": "cat",
                  "quantityOnHand": -1
                }
                """;

        mockMvc.perform(post("/api/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("validation_error"));

        mockMvc.perform(get("/api/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void updatesStockForExistingPet() throws Exception {
        mockMvc.perform(patch("/api/pets/1/stock")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantityOnHand\":7}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.quantityOnHand").value(7));

        mockMvc.perform(get("/api/pets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantityOnHand").value(7));
    }

    @Test
    void rejectsNegativeStockAndPreservesCurrentQuantity() throws Exception {
        mockMvc.perform(patch("/api/pets/1/stock")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantityOnHand\":-1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("validation_error"));

        MvcResult result = mockMvc.perform(get("/api/pets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantityOnHand").value(3))
                .andReturn();
        assertThat(result.getResponse().getContentAsString()).contains("\"quantityOnHand\":3");
    }

    @Test
    void returnsNotFoundWhenUpdatingUnknownPet() throws Exception {
        mockMvc.perform(patch("/api/pets/999/stock")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantityOnHand\":1}"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("not_found"));
    }

    @Test
    void rejectsMalformedStockRequest() throws Exception {
        mockMvc.perform(patch("/api/pets/1/stock")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantityOnHand\":"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("malformed_request"));
    }
}
