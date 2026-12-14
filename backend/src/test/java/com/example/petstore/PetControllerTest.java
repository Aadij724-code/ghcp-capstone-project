package com.example.petstore;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.nullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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
    void retrievesPetById() throws Exception {
        mockMvc.perform(get("/api/pets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Milo"))
                .andExpect(jsonPath("$.species").value("cat"))
                .andExpect(jsonPath("$.breed").value("Domestic shorthair"))
                .andExpect(jsonPath("$.quantityOnHand").value(3));
    }

    @Test
    void returnsNotFoundForUnknownPetId() throws Exception {
        mockMvc.perform(get("/api/pets/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("not_found"));
    }

    @Test
    void retrievesPetWithNullBreed() throws Exception {
        String request = """
                {
                  "name": "Pip",
                  "species": "rabbit",
                  "quantityOnHand": 4
                }
                """;
        MvcResult created = mockMvc.perform(post("/api/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andReturn();
        long id = objectMapper.readTree(created.getResponse().getContentAsString())
                .get("id")
                .asLong();

        mockMvc.perform(get("/api/pets/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Pip"))
                .andExpect(jsonPath("$.species").value("rabbit"))
                .andExpect(jsonPath("$.breed").hasJsonPath())
                .andExpect(jsonPath("$.breed").value(nullValue()))
                .andExpect(jsonPath("$.quantityOnHand").value(4));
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

        mockMvc.perform(post("/api/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Pip"))
                .andExpect(jsonPath("$.quantityOnHand").value(4))
                .andExpect(header().string("Location", matchesPattern("/api/pets/\\d+")));

        mockMvc.perform(get("/api/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[2].name").value("Pip"));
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
}
