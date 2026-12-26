package macrotracker;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
public class MacroControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Autowired
    private PortionService portionService;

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

    @Test
    @Transactional
    public void shouldDeleteOnlySelectedPortionAndKeepProduct() throws Exception {
        User user = userService.createUser("Ola", 65, 170, 23, Gender.F, ActivityLevel.MODERATE);
        Product banana = productService.createProduct("Banan testowy", 1.1, 23, 0.3, 89);

        Portion first = portionService.addPortion(banana.getName(), 50, user);
        Portion second = portionService.addPortion(banana.getName(), 150, user);

        DailyLog dailyLog = first.getDailyLog();

        mockMvc.perform(delete("/porcje").param("portionId", second.getId().toString())).andExpect(status().isNoContent());

        List<Portion> remaining = portionService.findByDailyLog(dailyLog);

        assertEquals(1, remaining.size());
        assertEquals(first.getId(), remaining.getFirst().getId());
        assertNotNull(productService.findByName(banana.getName()));
    }

    @Test
    public void shouldReturnNotFoundWhenPortionDoesNotExist() throws Exception {
        mockMvc.perform(delete("/porcje").param("portionId", "999999")).andExpect(status().isNotFound());
    }
}
