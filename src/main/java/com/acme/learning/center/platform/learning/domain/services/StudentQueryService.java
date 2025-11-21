package com.acme.learning.center.platform.learning.domain.services;

import com.acme.learning.center.platform.learning.domain.model.aggregates.Student;
import com.acme.learning.center.platform.learning.domain.model.queries.*;

import java.util.Optional;

/**
 * Service interface for handling student-related queries.
 */
public interface StudentQueryService {
    /**
     * Handles the query to get all enrollments by ACME student record ID.
     */
    Optional<Student> handle(GetStudentByProfileIdQuery query);

    /**
     * Handles the query to get all enrollments by ACME student record ID.
     */
    Optional<Student> handle(GetStudentByAcmeStudentRecordIdQuery query);

    /**
     * Handles the query to check existence by ACME student record ID.
     */
    boolean handle(ExistsByAcmeStudentRecordIdQuery query);
}
