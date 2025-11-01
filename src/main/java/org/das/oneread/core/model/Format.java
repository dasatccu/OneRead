package org.das.oneread.core.model;

public enum Format {
    CSV("csv"),
    JSON("json"),
    YAML("x-yaml");

    private final String fileExtension;

    Format(String fileExtension){
        this.fileExtension = fileExtension;
    }

    public String getValue() {
        return this.fileExtension;
    }
}
