package br.com.coupon.manager.coupon;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CouponApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createGetAndDelete_flow() throws Exception {
        String createBody = """
            {"code":"SAVE-60!","description":"Integration test","discountValue":1.5,"expirationDate":"2099-12-31","published":true}
            """;

        String createResponse = mockMvc.perform(post("/api/coupons")
                .contentType(MediaType.APPLICATION_JSON)
                .content(createBody))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.code").value("SAVE60"))
            .andExpect(jsonPath("$.description").value("Integration test"))
            .andExpect(jsonPath("$.published").value(true))
            .andReturn().getResponse().getContentAsString();

        long id = new ObjectMapper().readTree(createResponse).get("id").longValue();

        mockMvc.perform(get("/api/coupons/" + id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(id))
            .andExpect(jsonPath("$.code").value("SAVE60"));

        mockMvc.perform(delete("/api/coupons/" + id))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/coupons/" + id))
            .andExpect(status().isNotFound());

        mockMvc.perform(delete("/api/coupons/" + id))
            .andExpect(status().isConflict());
    }
}
