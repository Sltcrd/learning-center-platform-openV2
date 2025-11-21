package com.acme.learning.center.platform.learning.interfaces.resources;

public record StudentResource(String acmeStudentRecordId,
                              Long profileId,
                              Integer totalCompletedCourses,
                              Integer totalCompletedTutorials) {
}
