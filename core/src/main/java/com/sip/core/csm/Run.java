package com.sip.core.csm;

import java.util.ArrayList;
import java.util.List;

public class Run {

    private String id;
    private String name;
    private double confidence;
    private List<Module> modules = new ArrayList<>();
    private List<Finding> findings = new ArrayList<>();
    private List<Rule> rules = new ArrayList<>();
    private List<Dependency> dependencies = new ArrayList<>();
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

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public List<Module> getModules() {
        return modules;
    }

    public void setModules(List<Module> modules) {
        this.modules = modules;
    }

    public List<Finding> getFindings() {
        return findings;
    }

    public void setFindings(List<Finding> findings) {
        this.findings = findings;
    }

    public List<Rule> getRules() {
        return rules;
    }

    public void setRules(List<Rule> rules) {
        this.rules = rules;
    }

    public List<Dependency> getDependencies() {
        return dependencies;
    }

    public void setDependencies(List<Dependency> dependencies) {
        this.dependencies = dependencies;
    }

    public List<SourceRef> getSourceRefs() {
        return sourceRefs;
    }

    public void setSourceRefs(List<SourceRef> sourceRefs) {
        this.sourceRefs = sourceRefs;
    }
}
