package com.sip.api.report;

import com.sip.api.error.GlobalExceptionHandler;
import com.sip.api.run.RunService;
import com.sip.api.run.RunStatus;
import com.sip.api.run.RunSummary;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RunReportController.class)
@Import({RunReportService.class, GlobalExceptionHandler.class})
class RunReportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RunService runService;

    @Test
    void returnsDeterministicReport() throws Exception {
        RunSummary summary = new RunSummary("run-123", RunStatus.CREATED);
        summary.setCoverage(0.25d);
        summary.setConfidenceAverage(0.5d);
        when(runService.getRun("run-123")).thenReturn(summary);

        mockMvc.perform(get("/api/v1/reports/run-123/json")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.runId").value("run-123"))
            .andExpect(jsonPath("$.status").value("CREATED"))
            .andExpect(jsonPath("$.systemMap.modules").value(0))
            .andExpect(jsonPath("$.systemMap.entities").value(0))
            .andExpect(jsonPath("$.systemMap.configKeys").value(0))
            .andExpect(jsonPath("$.findings").isArray())
            .andExpect(jsonPath("$.coverage.coverage").value(0.25d))
            .andExpect(jsonPath("$.coverage.confidenceAverage").value(0.5d));
    }

    @Test
    void propagatesNotFound() throws Exception {
        when(runService.getRun("missing"))
            .thenThrow(new ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Run not found"));

        mockMvc.perform(get("/api/v1/reports/missing/json"))
            .andExpect(status().isNotFound());
    }
}
