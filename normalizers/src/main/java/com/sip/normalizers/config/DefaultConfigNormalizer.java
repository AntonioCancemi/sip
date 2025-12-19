package com.sip.normalizers.config;

import com.sip.connectors.common.NormalizedArtifact;
import com.sip.connectors.common.SourceRef;
import com.sip.core.csm.ConfigKey;
import com.sip.core.csm.SourceRefType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class DefaultConfigNormalizer {

    public List<ConfigKey> normalize(List<NormalizedArtifact> artifacts) {
        if (artifacts == null || artifacts.isEmpty()) {
            return Collections.emptyList();
        }

        return artifacts.stream()
            .filter(artifact -> artifact.getKey() != null && !artifact.getKey().isBlank())
            .map(this::toConfigKey)
            .collect(Collectors.toList());
    }

    private ConfigKey toConfigKey(NormalizedArtifact artifact) {
        ConfigKey configKey = new ConfigKey();
        configKey.setId(artifact.getKey());
        configKey.setName(artifact.getKey());
        configKey.setValue(artifact.getValue());
        configKey.setConfidence(0.4d);
        configKey.setSourceRefs(mapSourceRefs(artifact.getSourceRef()));
        return configKey;
    }

    private List<com.sip.core.csm.SourceRef> mapSourceRefs(SourceRef sourceRef) {
        List<com.sip.core.csm.SourceRef> refs = new ArrayList<>();
        if (sourceRef == null) {
            return refs;
        }
        com.sip.core.csm.SourceRef csmRef = new com.sip.core.csm.SourceRef();
        csmRef.setId(UUID.nameUUIDFromBytes(sourceRef.getFile().getBytes()).toString());
        csmRef.setType(SourceRefType.FILE);
        csmRef.setLocation(sourceRef.getFile());
        if (sourceRef.getLineStart() != null) {
            csmRef.setLine(sourceRef.getLineStart());
        }
        csmRef.setDescription("Extracted from config XML");
        refs.add(csmRef);
        return refs;
    }
}
