package com.sip.core.csm;

import java.util.ArrayList;
import java.util.List;

public class Dependency {

    private String id;
    private DependencyType type = DependencyType.UNKNOWN;
    private String fromId;
    private String toId;
    private double confidence;
    private List<SourceRef> sourceRefs = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public DependencyType getType() {
        return type;
    }

    public void setType(DependencyType type) {
        this.type = type;
    }

    public String getFromId() {
        return fromId;
    }

    public void setFromId(String fromId) {
        this.fromId = fromId;
    }

    public String getToId() {
        return toId;
    }

    public void setToId(String toId) {
        this.toId = toId;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public List<SourceRef> getSourceRefs() {
        return sourceRefs;
    }

    public void setSourceRefs(List<SourceRef> sourceRefs) {
        this.sourceRefs = sourceRefs;
    }
}
