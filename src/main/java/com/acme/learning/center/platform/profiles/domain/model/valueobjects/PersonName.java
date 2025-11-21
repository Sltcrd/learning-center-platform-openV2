package com.acme.learning.center.platform.profiles.domain.model.valueobjects;

public record PersonName(String firstName, String lastName) {

    public PersonName {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name cannot be null or blank.");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name cannot be null or blank.");
        }
    }

    public String fullName() {
        return String.format("%s %s", firstName, lastName);
    }
    public PersonName() {
        this(null, null);
    }

}
