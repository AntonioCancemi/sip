package com.sip.api.explain;

import jakarta.validation.constraints.NotBlank;

public class ExplainRequest {

    @NotBlank(message = "question is required")
    private String question;

    private String runId;

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getRunId() {
        return runId;
    }

    public void setRunId(String runId) {
        this.runId = runId;
    }
}
