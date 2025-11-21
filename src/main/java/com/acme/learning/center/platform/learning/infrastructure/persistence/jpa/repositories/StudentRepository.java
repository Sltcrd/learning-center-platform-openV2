package com.acme.learning.center.platform.learning.infrastructure.persistence.jpa.repositories;

import com.acme.learning.center.platform.learning.domain.model.aggregates.Student;
import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;
import com.acme.learning.center.platform.learning.domain.model.valueobjects.ProfileId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository interface for Student entity.
 */
public interface StudentRepository extends JpaRepository<Student, AcmeStudentRecordId> {
    Optional<Student> findByAcmeStudentRecordId(AcmeStudentRecordId studentRecordId);
    Optional<Student> findByProfileId(ProfileId profileId);
    boolean existsByAcmeStudentRecordId(AcmeStudentRecordId studentRecordId);
}
