package com.acme.learning.center.platform.learning.application.internal.queryservices;

import com.acme.learning.center.platform.learning.domain.model.aggregates.Student;
import com.acme.learning.center.platform.learning.domain.model.queries.ExistsByAcmeStudentRecordIdQuery;
import com.acme.learning.center.platform.learning.domain.model.queries.GetStudentByAcmeStudentRecordIdQuery;
import com.acme.learning.center.platform.learning.domain.model.queries.GetStudentByProfileIdQuery;
import com.acme.learning.center.platform.learning.domain.services.StudentQueryService;
import com.acme.learning.center.platform.learning.infrastructure.persistence.jpa.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentQueryServiceImpl implements StudentQueryService {
    private final StudentRepository studentRepository;

    public StudentQueryServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Handles the query to get all enrollments by ACME student record ID.
     *
     * @param query GetStudentByProfileIdQuery
     */
    @Override
    public Optional<Student> handle(GetStudentByProfileIdQuery query) {
        return studentRepository.findByProfileId(query.profileId());
    }

    /**
     * Handles the query to get all enrollments by ACME student record ID.
     */
    @Override
    public Optional<Student> handle(GetStudentByAcmeStudentRecordIdQuery query) {
        return studentRepository.findByAcmeStudentRecordId(query.studentRecordId());
    }

    /**
     * Handles the query to check existence by ACME student record ID.
     */
    @Override
    public boolean handle(ExistsByAcmeStudentRecordIdQuery query) {
        return studentRepository.existsByAcmeStudentRecordId(query.studentRecordId());
    }
}
