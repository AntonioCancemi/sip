package com.sip.core.csm;

import java.util.ArrayList;
import java.util.List;

public class Module {

    private String id;
    private String name;
    private ModuleType type = ModuleType.UNKNOWN;
    private double confidence;
    private List<Entity> entities = new ArrayList<>();
    private List<ConfigKey> configKeys = new ArrayList<>();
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

    public ModuleType getType() {
        return type;
    }

    public void setType(ModuleType type) {
        this.type = type;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public List<Entity> getEntities() {
        return entities;
    }

    public void setEntities(List<Entity> entities) {
        this.entities = entities;
    }

    public List<ConfigKey> getConfigKeys() {
        return configKeys;
    }

    public void setConfigKeys(List<ConfigKey> configKeys) {
        this.configKeys = configKeys;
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
