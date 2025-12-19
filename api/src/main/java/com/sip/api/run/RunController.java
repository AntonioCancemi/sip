package com.sip.api.run;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/runs")
public class RunController {

    private final RunService runService;

    public RunController(RunService runService) {
        this.runService = runService;
    }

    @PostMapping
    public ResponseEntity<RunSummary> createRun() {
        RunSummary summary = runService.createRun();
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/{runId}")
    public ResponseEntity<RunSummary> getRun(@PathVariable String runId) {
        RunSummary summary = runService.getRun(runId);
        return ResponseEntity.ok(summary);
    }
}
