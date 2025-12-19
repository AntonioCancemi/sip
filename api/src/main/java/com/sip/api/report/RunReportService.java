package com.sip.api.report;

import com.sip.api.run.RunService;
import com.sip.api.run.RunSummary;

import java.util.Collections;

import org.springframework.stereotype.Service;

@Service
public class RunReportService {

    private final RunService runService;

    public RunReportService(RunService runService) {
        this.runService = runService;
    }

    public RunReport buildReport(String runId) {
        RunSummary summary = runService.getRun(runId);
        RunReport report = new RunReport();
        report.setRunId(summary.getRunId());
        report.setStatus(summary.getStatus().name());

        SystemMapSummary systemMapSummary = new SystemMapSummary();
        systemMapSummary.setModules(0);
        systemMapSummary.setEntities(0);
        systemMapSummary.setConfigKeys(0);
        report.setSystemMap(systemMapSummary);

        report.setFindings(Collections.emptyList());

        CoverageSummary coverageSummary = new CoverageSummary();
        coverageSummary.setCoverage(summary.getCoverage());
        coverageSummary.setConfidenceAverage(summary.getConfidenceAverage());
        report.setCoverage(coverageSummary);
        return report;
    }
}
