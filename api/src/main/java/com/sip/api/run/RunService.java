package com.sip.api.run;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.http.HttpStatus;

@Service
public class RunService {

    private final Map<String, RunRecord> runs = new ConcurrentHashMap<>();

    public RunSummary createRun() {
        String runId = UUID.randomUUID().toString();
        RunRecord record = new RunRecord(runId, RunStatus.CREATED, Instant.now());
        runs.put(runId, record);
        return toSummary(record);
    }

    public RunSummary getRun(String runId) {
        RunRecord record = runs.get(runId);
        if (record == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Run not found");
        }
        return toSummary(record);
    }

    private RunSummary toSummary(RunRecord record) {
        RunSummary summary = new RunSummary(record.runId(), record.status());
        summary.setCoverage(record.coverage());
        summary.setConfidenceAverage(record.confidenceAverage());
        return summary;
    }

    private record RunRecord(String runId, RunStatus status, Instant createdAt, double coverage,
            double confidenceAverage) {
        RunRecord(String runId, RunStatus status, Instant createdAt) {
            this(runId, status, createdAt, 0.0d, 0.0d);
        }
    }
}
