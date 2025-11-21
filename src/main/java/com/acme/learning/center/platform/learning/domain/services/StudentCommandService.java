package com.acme.learning.center.platform.learning.domain.services;

import com.acme.learning.center.platform.learning.domain.model.commands.CreateStudentCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.UpdateCourseCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.UpdateStudentMetricsOnTutorialCompleteCommand;
import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;

/**
 * Service interface for handling student-related commands.
 */
public interface StudentCommandService {
    /**
     * Handles the creation of a new student.
     */
    AcmeStudentRecordId handle(CreateStudentCommand command);

    /**
     * Handles the update of an existing student.
     */
    AcmeStudentRecordId handle(
            UpdateStudentMetricsOnTutorialCompleteCommand command);
}
