package com.acme.learning.center.platform.learning.interfaces.resources;

public record RequestEnrollmentResource(String studentRecordId, Long courseId) {
    public RequestEnrollmentResource {
        if (studentRecordId == null || studentRecordId.isBlank()) {
            throw new IllegalArgumentException("Student Record Id is required");
        }
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("Course Id is required");
        }
    }
}
