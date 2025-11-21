package com.acme.learning.center.platform.learning.domain.model.queries;

/**
 * Query to retrieve enrollments by course ID.
 */
public record GetAllEnrollmentByCourseIdQuery(Long courseId) {
    public GetAllEnrollmentByCourseIdQuery {
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("courseId must be a " +
                    "positive number");
        }
    }
}
