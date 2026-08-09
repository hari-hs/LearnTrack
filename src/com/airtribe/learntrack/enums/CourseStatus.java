package com.airtribe.learntrack.enums;

public enum CourseStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive");

    private final String label;

    CourseStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
