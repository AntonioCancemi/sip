package com.sip.core.csm;

import java.util.ArrayList;
import java.util.List;

public class Finding {

    private String id;
    private String name;
    private Severity severity = Severity.LOW;
    private double confidence;
    private String description;
    private String entityId;
    private List<SourceRef> sourceRefs = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEntityId() {
        return entityId;
    }

    public void setEntityId(String entityId) {
        this.entityId = entityId;
    }

    public List<SourceRef> getSourceRefs() {
        return sourceRefs;
    }

    public void setSourceRefs(List<SourceRef> sourceRefs) {
        this.sourceRefs = sourceRefs;
    }
}
