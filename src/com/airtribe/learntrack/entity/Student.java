package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.util.InputValidator;

public class Student extends Person {

    private String batch;
    private boolean active;

    public Student(int id, String firstName, String lastName, String batch) {
        this(id, firstName, lastName, null, batch);
    }

    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = InputValidator.isBlank(batch) ? AppConstants.DEFAULT_BATCH : batch;
        this.active = true;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Student, batch " + batch + ")";
    }

    @Override
    public String toString() {
        return String.format("%-6d %-25s %-15s %-8s",
                getId(), getFirstName() + " " + getLastName(), batch, active ? "Active" : "Inactive");
    }
}
