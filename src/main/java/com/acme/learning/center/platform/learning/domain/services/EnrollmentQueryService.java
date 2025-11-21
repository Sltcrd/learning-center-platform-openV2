package com.acme.learning.center.platform.learning.domain.services;

import com.acme.learning.center.platform.learning.domain.model.aggregates.Enrollment;
import com.acme.learning.center.platform.learning.domain.model.queries.*;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for handling enrollment queries.
 */
public interface EnrollmentQueryService {

    Optional<Enrollment> handle(GetEnrollmentByIdQuery query);
    List<Enrollment> handle(GetAllEnrollmentsQuery query);
    List<Enrollment> handle(GetAllEnrollmentByCourseIdQuery query);
    Optional<Enrollment> handle(
            GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery query);
    List<Enrollment> handle(
        GetAllEnrollmentsByAcmeStudentRecordIdQuery  query
    );
}
