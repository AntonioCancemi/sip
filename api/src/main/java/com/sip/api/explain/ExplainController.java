package com.sip.api.explain;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/explain")
public class ExplainController {

    private final ConfigExplainService configExplainService;

    public ExplainController(ConfigExplainService configExplainService) {
        this.configExplainService = configExplainService;
    }

    @PostMapping
    public ResponseEntity<ExplainResponse> explain(@Valid @RequestBody ExplainRequest request) {
        ExplainResponse response = configExplainService.explain(request);
        return ResponseEntity.ok(response);
    }
}
