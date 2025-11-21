package com.acme.learning.center.platform.learning.domain.model.queries;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;
/**
 * Query to retrieve an enrollment by ACME student record ID and course ID.
 */
public record GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery(
        AcmeStudentRecordId studentRecordId, Long courseId
) {
    public GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery {
        if (studentRecordId == null ||
                studentRecordId.studentRecordId() == null ||
                studentRecordId.studentRecordId().isBlank()) {
            throw new IllegalArgumentException("studentRecordId must " +
                    "not be null or blank");
        }
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("courseId must be a " +
                    "positive number");
        }
    }
}
