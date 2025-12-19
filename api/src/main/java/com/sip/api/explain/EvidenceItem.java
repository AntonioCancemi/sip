package com.sip.api.explain;

public class EvidenceItem {

    private EvidenceSourceRef sourceRef;
    private String snippet;

    public EvidenceSourceRef getSourceRef() {
        return sourceRef;
    }

    public void setSourceRef(EvidenceSourceRef sourceRef) {
        this.sourceRef = sourceRef;
    }

    public String getSnippet() {
        return snippet;
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }
}
