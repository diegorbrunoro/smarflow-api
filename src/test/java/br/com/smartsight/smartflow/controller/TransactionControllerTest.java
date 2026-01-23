package br.com.smartsight.smartflow.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;


import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateTransactionWhenPayloadIsValid() throws Exception {
        String payload = """
                {
                  "type": "EXPENSE",
                  "description": "Nubank",
                  "amount": 1354.27
                }
                """;

        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.type").value("EXPENSE"))
                .andExpect(jsonPath("$.description").value("Nubank"))
                .andExpect(jsonPath("$.amount").value(1354.27));
    }

    @Test
    void shouldReturn400WhenPayloadIsInvalid() throws Exception {
        String payload = """
                {
                  "type": null,
                  "description": "",
                  "amount": -1
                }
                """;

        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Validation failed"))
                .andExpect(jsonPath("$.fields.description", not(emptyOrNullString())))
                .andExpect(jsonPath("$.fields.amount", not(emptyOrNullString())))
                .andExpect(jsonPath("$.fields.type", not(emptyOrNullString())));
    }

    @Test
    void shouldCalculateSummaryCorrectly() throws Exception {
        String income = """
                {
                  "type": "INCOME",
                  "description": "Salário",
                  "amount": 5000
                }
                """;

        String expense = """
                {
                  "type": "EXPENSE",
                  "description": "Nubank",
                  "amount": 1354.27
                }
                """;

        // cria 2 transações
        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(income))
                .andExpect(status().isOk());

        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(expense))
                .andExpect(status().isOk());

        // valida o summary
        mockMvc.perform(get("/summary"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.totalIncome").value(5000))
                .andExpect(jsonPath("$.totalExpense").value(1354.27))
                .andExpect(jsonPath("$.balance").value(3645.73));
    }
}
