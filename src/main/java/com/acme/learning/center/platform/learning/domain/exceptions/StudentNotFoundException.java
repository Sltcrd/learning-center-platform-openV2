package com.acme.learning.center.platform.learning.domain.exceptions;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(AcmeStudentRecordId studentRecordId) {
        super("Student with Acme student record ID "
                + studentRecordId.studentRecordId() + " not found.");
    }
}
