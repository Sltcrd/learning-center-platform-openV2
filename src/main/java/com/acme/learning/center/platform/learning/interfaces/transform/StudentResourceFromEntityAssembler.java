package com.acme.learning.center.platform.learning.interfaces.transform;

import com.acme.learning.center.platform.learning.domain.model.aggregates.Student;
import com.acme.learning.center.platform.learning.interfaces.resources.StudentResource;

public class StudentResourceFromEntityAssembler {
    public static StudentResource toResourceFromEntity(Student entity) {
        return new StudentResource(entity.getAcmeStudentRecordId().studentRecordId(),
                entity.getProfileId(),
                entity.getTotalCompletedCourses(),
                entity.getTotalCompletedTutorials());
    }
}
