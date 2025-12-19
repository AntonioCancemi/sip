package com.sip.api.report;

import java.util.ArrayList;
import java.util.List;

public class RunReport {

    private String runId;
    private String status;
    private SystemMapSummary systemMap = new SystemMapSummary();
    private List<FindingReportItem> findings = new ArrayList<>();
    private CoverageSummary coverage = new CoverageSummary();

    public String getRunId() {
        return runId;
    }

    public void setRunId(String runId) {
        this.runId = runId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public SystemMapSummary getSystemMap() {
        return systemMap;
    }

    public void setSystemMap(SystemMapSummary systemMap) {
        this.systemMap = systemMap;
    }

    public List<FindingReportItem> getFindings() {
        return findings;
    }

    public void setFindings(List<FindingReportItem> findings) {
        this.findings = findings;
    }

    public CoverageSummary getCoverage() {
        return coverage;
    }

    public void setCoverage(CoverageSummary coverage) {
        this.coverage = coverage;
    }
}
