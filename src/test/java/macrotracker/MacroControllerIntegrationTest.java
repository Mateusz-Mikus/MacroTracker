package macrotracker;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class MacroControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void shouldCreateNewProduct() throws Exception {
        String requestJson = """
                {
                "name" : "Banan",
                "caloriesPer100g": 89,
                "protein" : 1.1,
                "carbohydrates": 23,
                "fat": 0.3
                }
                """;

        mockMvc.perform(post("/dodaj-produkt")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Banan"));
    }

    @Test
    public void shouldReturnConflictWhenProductAlreadyExists() throws Exception {
        String requestJson = """
                {
                    "name" : "Jablko",
                    "caloriesPer100g" : 52,
                    "protein" : 0.3,
                    "carbohydrates" : 14,
                    "fat" : 0.2
                }
                """;

        mockMvc.perform(post("/dodaj-produkt")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isCreated());


        mockMvc.perform(post("/dodaj-produkt")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isConflict())
                .andExpect(content().string("Produkt o takiej nazwie już istnieje")
                );
    }

    @Test
    public void shouldReturnBadRequestWhenProteinIsMissing() throws Exception {
        String requestJson = """
                {
                    "name" : "Testowy produkt",
                    "caloriesPer100g" : 100,
                    "carbohydrates" : 20,
                    "fat" : 5
                }
                """;

        mockMvc.perform(post("/dodaj-produkt")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isBadRequest());
    }


}
