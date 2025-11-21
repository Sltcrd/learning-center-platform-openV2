package com.acme.learning.center.platform.learning.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.util.UUID;

/**
 * Value object representing a unique identifier
 * for a student's record in the learning platform.
 * @param studentRecordId the unique identifier for the student record
 */
@Embeddable
public record AcmeStudentRecordId(String studentRecordId) {
    public AcmeStudentRecordId() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Constructor with validation.
     * @param studentRecordId the unique identifier for the student record
     */
    public AcmeStudentRecordId {
        if (studentRecordId == null || studentRecordId.isBlank()) {
            throw new IllegalArgumentException("studentRecordId cannot be null or blank");
        }
    }
}
