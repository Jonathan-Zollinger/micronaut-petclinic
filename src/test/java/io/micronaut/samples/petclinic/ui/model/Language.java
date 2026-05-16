package io.micronaut.samples.petclinic.ui.model;

public enum Language {
    ENGLISH("English"),
    ESPAÑOL("Español"),
    DEUTSCH("Deutsch");

    private final String label;
    Language(String label) { this.label = label; }
    public String getLabel() { return label; }
}
