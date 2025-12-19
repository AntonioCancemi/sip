package com.sip.api.explain;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sip.api.error.GlobalExceptionHandler;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebMvcTest(controllers = ExplainController.class)
@Import(GlobalExceptionHandler.class)
class ExplainControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ConfigExplainService configExplainService;

    @Test
    void explainReturnsStructuredPayload() throws Exception {
        ExplainRequest request = new ExplainRequest();
        request.setQuestion("service.timeout");

        ExplainResponse explainResponse = new ExplainResponse();
        explainResponse.setAnswer("ok");
        explainResponse.setConfidence(0.4d);
        explainResponse.setAssumptions(List.of("Static"));
        explainResponse.setMissingInformation(List.of());
        EvidenceSourceRef ref = new EvidenceSourceRef("id", "FILE", "path");
        EvidenceItem item = new EvidenceItem();
        item.setSourceRef(ref);
        item.setSnippet("value");
        explainResponse.setEvidence(List.of(item));
        when(configExplainService.explain(any(ExplainRequest.class))).thenReturn(explainResponse);

        mockMvc.perform(post("/api/v1/explain")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.answer").isString())
            .andExpect(jsonPath("$.confidence").isNumber())
            .andExpect(jsonPath("$.assumptions").isArray())
            .andExpect(jsonPath("$.missingInformation").isArray())
            .andExpect(jsonPath("$.evidence").isArray())
            .andExpect(jsonPath("$.evidence[0].sourceRef.id").value("id"))
            .andExpect(jsonPath("$.evidence[0].sourceRef.type").value("FILE"))
            .andExpect(jsonPath("$.evidence[0].snippet").isString());
    }

    @Test
    void explainRequestRequiresQuestion() throws Exception {
        ExplainRequest request = new ExplainRequest();

        mockMvc.perform(post("/api/v1/explain")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.message").value("question is required"));
    }
}
