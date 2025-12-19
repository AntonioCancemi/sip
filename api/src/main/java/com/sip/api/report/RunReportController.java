package com.sip.api.report;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reports")
public class RunReportController {

    private final RunReportService runReportService;

    public RunReportController(RunReportService runReportService) {
        this.runReportService = runReportService;
    }

    @GetMapping("/{runId}/json")
    public ResponseEntity<RunReport> getRunReport(@PathVariable String runId) {
        RunReport report = runReportService.buildReport(runId);
        return ResponseEntity.ok(report);
    }
}
