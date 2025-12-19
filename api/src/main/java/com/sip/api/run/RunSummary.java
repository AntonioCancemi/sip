package com.sip.api.run;

public class RunSummary {

    private String runId;
    private RunStatus status;
    private double coverage;
    private double confidenceAverage;

    public RunSummary(String runId, RunStatus status) {
        this.runId = runId;
        this.status = status;
    }

    public String getRunId() {
        return runId;
    }

    public void setRunId(String runId) {
        this.runId = runId;
    }

    public RunStatus getStatus() {
        return status;
    }

    public void setStatus(RunStatus status) {
        this.status = status;
    }

    public double getCoverage() {
        return coverage;
    }

    public void setCoverage(double coverage) {
        this.coverage = coverage;
    }

    public double getConfidenceAverage() {
        return confidenceAverage;
    }

    public void setConfidenceAverage(double confidenceAverage) {
        this.confidenceAverage = confidenceAverage;
    }
}
