CREATE TABLE runs (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255),
    status VARCHAR(32) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE modules (
    id VARCHAR(64) PRIMARY KEY,
    run_id VARCHAR(64) NOT NULL,
    name VARCHAR(255),
    type VARCHAR(64),
    confidence DOUBLE PRECISION DEFAULT 0,
    FOREIGN KEY (run_id) REFERENCES runs(id)
);

CREATE TABLE entities (
    id VARCHAR(64) PRIMARY KEY,
    run_id VARCHAR(64) NOT NULL,
    module_id VARCHAR(64),
    name VARCHAR(255),
    type VARCHAR(64),
    confidence DOUBLE PRECISION DEFAULT 0,
    FOREIGN KEY (run_id) REFERENCES runs(id)
);

CREATE TABLE operations (
    id VARCHAR(64) PRIMARY KEY,
    run_id VARCHAR(64) NOT NULL,
    entity_id VARCHAR(64),
    name VARCHAR(255),
    type VARCHAR(64),
    confidence DOUBLE PRECISION DEFAULT 0,
    FOREIGN KEY (run_id) REFERENCES runs(id)
);

CREATE TABLE rules (
    id VARCHAR(64) PRIMARY KEY,
    run_id VARCHAR(64) NOT NULL,
    name VARCHAR(255),
    type VARCHAR(64),
    severity VARCHAR(32),
    confidence DOUBLE PRECISION DEFAULT 0,
    FOREIGN KEY (run_id) REFERENCES runs(id)
);

CREATE TABLE config_keys (
    id VARCHAR(64) PRIMARY KEY,
    run_id VARCHAR(64) NOT NULL,
    module_id VARCHAR(64),
    name VARCHAR(255),
    value TEXT,
    confidence DOUBLE PRECISION DEFAULT 0,
    FOREIGN KEY (run_id) REFERENCES runs(id)
);

CREATE TABLE dependencies (
    id VARCHAR(64) PRIMARY KEY,
    run_id VARCHAR(64) NOT NULL,
    from_id VARCHAR(64),
    to_id VARCHAR(64),
    type VARCHAR(64),
    confidence DOUBLE PRECISION DEFAULT 0,
    FOREIGN KEY (run_id) REFERENCES runs(id)
);

CREATE TABLE source_refs (
    id VARCHAR(64) PRIMARY KEY,
    run_id VARCHAR(64) NOT NULL,
    ref_type VARCHAR(64),
    location TEXT,
    line INTEGER,
    description TEXT,
    FOREIGN KEY (run_id) REFERENCES runs(id)
);

CREATE TABLE findings (
    id VARCHAR(64) PRIMARY KEY,
    run_id VARCHAR(64) NOT NULL,
    entity_id VARCHAR(64),
    name VARCHAR(255),
    severity VARCHAR(32),
    confidence DOUBLE PRECISION DEFAULT 0,
    description TEXT,
    FOREIGN KEY (run_id) REFERENCES runs(id)
);

CREATE INDEX idx_runs_name ON runs(name);

CREATE INDEX idx_modules_run_id ON modules(run_id);
CREATE INDEX idx_modules_name ON modules(name);

CREATE INDEX idx_entities_run_id ON entities(run_id);
CREATE INDEX idx_entities_name ON entities(name);

CREATE INDEX idx_operations_run_id ON operations(run_id);
CREATE INDEX idx_operations_name ON operations(name);

CREATE INDEX idx_rules_run_id ON rules(run_id);
CREATE INDEX idx_rules_name ON rules(name);

CREATE INDEX idx_config_keys_run_id ON config_keys(run_id);
CREATE INDEX idx_config_keys_name ON config_keys(name);

CREATE INDEX idx_dependencies_run_id ON dependencies(run_id);

CREATE INDEX idx_source_refs_run_id ON source_refs(run_id);

CREATE INDEX idx_findings_run_id ON findings(run_id);
CREATE INDEX idx_findings_name ON findings(name);
