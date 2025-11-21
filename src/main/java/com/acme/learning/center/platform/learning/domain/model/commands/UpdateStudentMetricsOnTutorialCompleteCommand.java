package com.acme.learning.center.platform.learning.domain.model.commands;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;

public record UpdateStudentMetricsOnTutorialCompleteCommand(
        AcmeStudentRecordId studentRecordId) {
    public UpdateStudentMetricsOnTutorialCompleteCommand {
        if (studentRecordId == null || studentRecordId.studentRecordId() == null
        || studentRecordId.studentRecordId().isBlank()) {
            throw new IllegalArgumentException("Student Record ID cannot be null" +
                    " or blank.");
        }
    }
}
