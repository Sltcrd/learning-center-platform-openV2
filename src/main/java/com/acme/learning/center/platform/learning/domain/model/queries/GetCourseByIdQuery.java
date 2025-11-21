package com.acme.learning.center.platform.learning.domain.model.queries;

/**
 * Query to get a course by its ID.
 */
public record GetCourseByIdQuery(Long courseId) {
    public GetCourseByIdQuery {
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("courseId must be a " +
                    "positive non-null value");
        }
    }
}
