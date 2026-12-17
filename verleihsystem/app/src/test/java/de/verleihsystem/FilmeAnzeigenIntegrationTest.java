package de.verleihsystem;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

/** Prüft den ganzen Weg vom Controller bis zur Datenbank, inklusive Flyway-Migration. */
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:test")
class FilmeAnzeigenIntegrationTest {

    @Autowired
    private WebApplicationContext context;

    @Test
    void liefertFilmeAusDerDatenbankNachTitelSortiert() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context).build();

        mockMvc.perform(get("/api/filme"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(20))
                .andExpect(jsonPath("$[0].id").isNumber())
                .andExpect(jsonPath("$[0].titel").value("Alien"))
                .andExpect(jsonPath("$[0].genre").value("Horror"))
                .andExpect(jsonPath("$[0].erscheinungsjahr").value(1979))
                .andExpect(jsonPath("$[0].regisseur").value("Ridley Scott"))
                .andExpect(jsonPath("$[0].fsk").value(16))
                .andExpect(jsonPath("$[19].titel").value("Zurück in die Zukunft"));
    }
}
