package com.acme.learning.center.platform.learning.domain.exceptions;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;

public class EnrollmentNotFoundException extends RuntimeException {
    public EnrollmentNotFoundException(Long enrollmentId) {
        super("Enrollment with ID "
                + enrollmentId + " not found.");
    }
}
