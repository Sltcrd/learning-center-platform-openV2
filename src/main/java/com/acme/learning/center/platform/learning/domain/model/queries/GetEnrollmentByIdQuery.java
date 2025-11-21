package com.acme.learning.center.platform.learning.domain.model.queries;

/**
 * Query to retrieve an enrollment by its ID.
 */

public record GetEnrollmentByIdQuery(Long enrollmentId) {
    public GetEnrollmentByIdQuery {
        if (enrollmentId == null || enrollmentId <= 0) {
            throw new IllegalArgumentException("enrollmentId must be a " +
                    "positive number");
        }
    }
}
