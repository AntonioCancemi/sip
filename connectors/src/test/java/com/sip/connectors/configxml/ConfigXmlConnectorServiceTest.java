package com.sip.connectors.configxml;

import com.sip.connectors.common.NormalizedArtifact;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ConfigXmlConnectorServiceTest {

    private final ConfigXmlConnectorService service = new ConfigXmlConnectorService();

    @Test
    void readArtifactsParsesKeyValues() throws Exception {
        Path directory = Path.of("src", "test", "resources", "configs");

        List<NormalizedArtifact> artifacts = service.readArtifacts(directory);

        assertFalse(artifacts.isEmpty(), "Expected artifacts from sample configs");
        Map<String, String> map = artifacts.stream()
            .collect(Collectors.toMap(NormalizedArtifact::getKey, NormalizedArtifact::getValue));
        assertEquals("https://example.com/api", map.get("api.url"));
        assertEquals("30", map.get("timeout.seconds"));
        assertEquals("5", map.get("retry.count"));
        assertEquals("enabled", map.get("feature.flag"));
        artifacts.forEach(a -> {
            assertFalse(a.getSourceRef().getFile().isBlank());
        });
    }
}
