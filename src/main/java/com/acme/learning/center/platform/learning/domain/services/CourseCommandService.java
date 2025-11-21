package com.acme.learning.center.platform.learning.domain.services;

import com.acme.learning.center.platform.learning.domain.model.aggregates.Course;
import com.acme.learning.center.platform.learning.domain.model.commands.AddTutorialToCourseLearningPathCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.CreateCourseCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.DeleteCourseCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.UpdateCourseCommand;

import java.util.Optional;

/**
 * Service interface for handling course-related commands.
 */
public interface CourseCommandService {
    /**
     * Handles the creation of a new course.
     */
    Long handle(CreateCourseCommand command);
    /**
     * Handles the update of an existing course.
     */
    Optional<Course> handle(UpdateCourseCommand command);
    /**
     * Handles the deletion of a course.
     */
    void handle(DeleteCourseCommand command);

    /**
     * Handles adding a tutorial to a course's learning path.
     */
    void handle(AddTutorialToCourseLearningPathCommand command);
}
