package com.sip.api.explain;

import com.sip.connectors.common.NormalizedArtifact;
import com.sip.connectors.common.SourceRef;
import com.sip.connectors.configxml.ConfigXmlConnectorService;
import com.sip.core.csm.ConfigKey;
import com.sip.core.csm.SourceRefType;
import com.sip.normalizers.config.DefaultConfigNormalizer;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ConfigExplainService {

    private final ConfigXmlConnectorService connectorService = new ConfigXmlConnectorService();
    private final DefaultConfigNormalizer normalizer = new DefaultConfigNormalizer();
    private final Path configDirectory;

    public ConfigExplainService(@Value("${sip.config.path:configs}") String configDirectory) {
        this.configDirectory = Path.of(configDirectory);
    }

    public ExplainResponse explain(ExplainRequest request) {
        String key = request.getQuestion().trim();
        List<ConfigKey> configKeys = loadConfigKeys();
        Optional<ConfigKey> match = configKeys.stream()
            .filter(k -> k.getName() != null && k.getName().equalsIgnoreCase(key))
            .findFirst();

        ExplainResponse response = new ExplainResponse();
        response.setAssumptions(List.of("Static XML config snapshot", "No runtime execution"));
        if (match.isPresent()) {
            ConfigKey configKey = match.get();
            response.setAnswer("Config '" + configKey.getName() + "' = \"" + nullToEmpty(configKey.getValue()) + "\"");
            response.setConfidence(configKey.getConfidence());
            response.setMissingInformation(Collections.emptyList());
            response.setEvidence(buildEvidence(configKey));
        } else {
            response.setAnswer("Config key '" + key + "' not found in snapshot");
            response.setConfidence(0.1d);
            response.setMissingInformation(List.of("Provide additional config sources or ensure the key exists"));
            response.setEvidence(Collections.emptyList());
        }
        return response;
    }

    private List<ConfigKey> loadConfigKeys() {
        List<NormalizedArtifact> artifacts;
        try {
            artifacts = connectorService.readArtifacts(configDirectory);
        } catch (IOException ex) {
            return Collections.emptyList();
        }
        return normalizer.normalize(artifacts);
    }

    private List<EvidenceItem> buildEvidence(ConfigKey configKey) {
        if (configKey.getSourceRefs() == null) {
            return Collections.emptyList();
        }
        return configKey.getSourceRefs().stream()
            .map(ref -> {
                EvidenceSourceRef sourceRef = new EvidenceSourceRef(ref.getId(),
                    ref.getType() != null ? ref.getType().name() : SourceRefType.FILE.name(),
                    ref.getLocation());
                EvidenceItem item = new EvidenceItem();
                item.setSourceRef(sourceRef);
                item.setSnippet("Value: \"" + nullToEmpty(configKey.getValue()) + "\"");
                return item;
            })
            .collect(Collectors.toList());
    }

    private String nullToEmpty(String value) {
        return value == null ? "" : value;
    }
}
