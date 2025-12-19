package com.sip.normalizers.config;

import com.sip.connectors.common.NormalizedArtifact;
import com.sip.connectors.common.SourceRef;
import com.sip.core.csm.ConfigKey;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DefaultConfigNormalizerTest {

    private final DefaultConfigNormalizer normalizer = new DefaultConfigNormalizer();

    @Test
    void normalizeMapsArtifactsToConfigKeys() {
        NormalizedArtifact artifact = new NormalizedArtifact();
        artifact.setKey("service.timeout");
        artifact.setValue("30");
        SourceRef sourceRef = new SourceRef("/configs/app.xml");
        sourceRef.setLineStart(12);
        artifact.setSourceRef(sourceRef);

        List<ConfigKey> configKeys = normalizer.normalize(List.of(artifact));

        assertEquals(1, configKeys.size());
        ConfigKey key = configKeys.get(0);
        assertEquals("service.timeout", key.getId());
        assertEquals("30", key.getValue());
        assertEquals(0.4d, key.getConfidence());
        assertEquals(1, key.getSourceRefs().size());
        assertEquals("/configs/app.xml", key.getSourceRefs().get(0).getLocation());
    }

    @Test
    void normalizeSkipsArtifactsWithoutKey() {
        NormalizedArtifact artifact = new NormalizedArtifact();
        artifact.setValue("value");

        List<ConfigKey> configKeys = normalizer.normalize(List.of(artifact));

        assertTrue(configKeys.isEmpty());
    }
}
