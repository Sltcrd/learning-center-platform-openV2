package com.acme.learning.center.platform.learning.domain.model.queries;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;

/**
 * Query to retrieve enrollments by ACME student record ID.
 */
public record GetAllEnrollmentsByAcmeStudentRecordIdQuery(
        AcmeStudentRecordId studentRecordId
) {
    public GetAllEnrollmentsByAcmeStudentRecordIdQuery {
        if (studentRecordId == null ||
        studentRecordId.studentRecordId() == null ||
        studentRecordId.studentRecordId().isBlank()) {
            throw new IllegalArgumentException("studentRecordId must " +
                    "not be null or blank");
        }
    }
}
