package com.acme.learning.center.platform.learning.application.internal.commandservices;

import com.acme.learning.center.platform.learning.application.internal.outboundservices.acl.ExternalProfileService;
import com.acme.learning.center.platform.learning.domain.exceptions.StudentNotFoundException;
import com.acme.learning.center.platform.learning.domain.model.aggregates.Student;
import com.acme.learning.center.platform.learning.domain.model.commands.CreateStudentCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.UpdateStudentMetricsOnTutorialCompleteCommand;
import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;
import com.acme.learning.center.platform.learning.domain.services.StudentCommandService;
import com.acme.learning.center.platform.learning.domain.services.StudentQueryService;
import com.acme.learning.center.platform.learning.infrastructure.persistence.jpa.repositories.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentCommandServiceImpl implements StudentCommandService {

    private final StudentRepository studentRepository;
    private final ExternalProfileService externalProfileService;

    public StudentCommandServiceImpl(StudentRepository studentRepository, ExternalProfileService externalProfileService) {
        this.studentRepository = studentRepository;
        this.externalProfileService = externalProfileService;
    }

    /**
     * Handles the creation of a new student.
     *
     * @param command
     */
    @Override
    public AcmeStudentRecordId handle(CreateStudentCommand command) {
        var profileId = externalProfileService.fetchProfileByEmail(command.email());
        if (profileId.isEmpty()) {
            profileId = externalProfileService.createProfile(
                    command.firstName(), command.lastName(), command.email(),
                    command.street(), command.number(), command.city(),
                    command.postalCode(), command.country());
        } else {
            studentRepository.findByProfileId(profileId.get()).ifPresent(student -> {
                var message = String.format("Student with ID %s already exists", student
                        .getAcmeStudentRecordId().studentRecordId());
                throw new IllegalArgumentException(message);
            });
        }
        if (profileId.isEmpty()) {
            throw new IllegalArgumentException("Error creating student profile");
        }

        var student = new Student(profileId.get());
        studentRepository.save(student);
        return student.getAcmeStudentRecordId();
    }

    /**
     * Handles the update of an existing student.
     *
     * @param command
     */
    @Override
    public AcmeStudentRecordId handle(UpdateStudentMetricsOnTutorialCompleteCommand command) {
        studentRepository.findByAcmeStudentRecordId(command.studentRecordId())
                .map(student -> {
                    student.updateMetricsOnTutorialCompleted();
                    studentRepository.save(student);
                    return student.getAcmeStudentRecordId();
                }).orElseThrow(()-> new StudentNotFoundException(command.studentRecordId()));
        return null;
    }
}
