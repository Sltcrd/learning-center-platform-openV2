package com.acme.learning.center.platform.learning.domain.exceptions;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;

public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(Long courseId) {
        super("Course with ID "
                + courseId + " not found.");
    }
}
