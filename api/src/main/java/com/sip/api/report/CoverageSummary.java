package com.sip.api.report;

public class CoverageSummary {

    private double coverage;
    private double confidenceAverage;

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
