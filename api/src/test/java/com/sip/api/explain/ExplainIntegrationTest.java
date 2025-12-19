package com.sip.api.explain;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = "sip.config.path=src/test/resources/configs")
@AutoConfigureMockMvc
class ExplainIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void xmlToConfigKeyToExplainResponse() throws Exception {
        ExplainRequest request = new ExplainRequest();
        request.setQuestion("service.timeout");

        mockMvc.perform(post("/api/v1/explain")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.answer").value("Config 'service.timeout' = \"45\""))
            .andExpect(jsonPath("$.confidence").value(0.4d))
            .andExpect(jsonPath("$.evidence[0].sourceRef.location").value(org.hamcrest.Matchers.containsString("sample-config.xml")));
    }
}
