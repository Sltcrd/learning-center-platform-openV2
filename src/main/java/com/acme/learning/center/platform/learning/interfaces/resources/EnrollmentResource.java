package com.acme.learning.center.platform.learning.interfaces.resources;

public record EnrollmentResource(Long enrollmentId,
                                 String studentRecordId,
                                 Long courseId,
                                 String status) {
}
