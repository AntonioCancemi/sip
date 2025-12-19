package com.sip.core.csm;

import java.util.ArrayList;
import java.util.List;

public class ConfigKey {

    private String id;
    private String name;
    private String value;
    private double confidence;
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

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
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
