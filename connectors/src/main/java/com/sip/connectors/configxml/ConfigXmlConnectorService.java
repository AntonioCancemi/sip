package com.sip.connectors.configxml;

import com.sip.connectors.common.NormalizedArtifact;
import com.sip.connectors.common.SourceRef;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class ConfigXmlConnectorService {

    public List<NormalizedArtifact> readArtifacts(Path directory) throws IOException {
        if (directory == null || !Files.isDirectory(directory)) {
            return Collections.emptyList();
        }

        List<NormalizedArtifact> artifacts = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory, "*.xml")) {
            for (Path file : stream) {
                artifacts.addAll(extractArtifacts(file));
            }
        }
        artifacts.sort(Comparator.comparing(NormalizedArtifact::getKey, Comparator.nullsLast(String::compareTo)));
        return artifacts;
    }

    private List<NormalizedArtifact> extractArtifacts(Path file) throws IOException {
        List<NormalizedArtifact> artifacts = new ArrayList<>();
        Document document = parseDocument(file);
        NodeList nodes = document.getElementsByTagName("*");
        for (int i = 0; i < nodes.getLength(); i++) {
            Node node = nodes.item(i);
            if (node instanceof Element element) {
                String key = resolveKey(element);
                if (key == null) {
                    continue;
                }
                String value = normalize(element.getTextContent());
                NormalizedArtifact artifact = new NormalizedArtifact();
                artifact.setKey(key);
                artifact.setValue(value);
                SourceRef sourceRef = new SourceRef(file.toAbsolutePath().toString());
                artifact.setSourceRef(sourceRef);
                artifacts.add(artifact);
            }
        }
        return artifacts;
    }

    private Document parseDocument(Path file) throws IOException {
        try (InputStream inputStream = Files.newInputStream(file)) {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(false);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            return builder.parse(inputStream);
        } catch (ParserConfigurationException | SAXException ex) {
            throw new IOException("Unable to parse XML config: " + file, ex);
        }
    }

    private String resolveKey(Element element) {
        if (element.hasAttribute("key")) {
            return element.getAttribute("key").trim();
        }
        if (element.hasAttribute("name")) {
            return element.getAttribute("name").trim();
        }
        if ("property".equalsIgnoreCase(element.getTagName()) && element.hasAttribute("id")) {
            return element.getAttribute("id").trim();
        }
        return null;
    }

    private String normalize(String value) {
        if (value == null) {
            return "";
        }
        return value.trim();
    }
}
