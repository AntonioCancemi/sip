package com.sip.api.run;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(RunController.class)
class RunControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RunService runService;

    @Test
    void createRunReturnsCreatedSummary() throws Exception {
        RunSummary summary = new RunSummary("run-123", RunStatus.CREATED);
        when(runService.createRun()).thenReturn(summary);

        mockMvc.perform(post("/api/v1/runs").contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.runId").value("run-123"))
            .andExpect(jsonPath("$.status").value("CREATED"))
            .andExpect(jsonPath("$.coverage").value(0.0))
            .andExpect(jsonPath("$.confidenceAverage").value(0.0));
    }

    @Test
    void getRunReturnsSummary() throws Exception {
        RunSummary summary = new RunSummary("run-456", RunStatus.CREATED);
        summary.setCoverage(0.0);
        summary.setConfidenceAverage(0.0);
        when(runService.getRun(eq("run-456"))).thenReturn(summary);

        mockMvc.perform(get("/api/v1/runs/run-456"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.runId").value("run-456"))
            .andExpect(jsonPath("$.status").value("CREATED"))
            .andExpect(jsonPath("$.coverage").value(0.0))
            .andExpect(jsonPath("$.confidenceAverage").value(0.0));
    }
}
